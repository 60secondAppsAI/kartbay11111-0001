package com.kartbay11111.service.impl;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;



import com.kartbay11111.dao.GenericDAO;
import com.kartbay11111.service.GenericService;
import com.kartbay11111.service.impl.GenericServiceImpl;
import com.kartbay11111.dao.UserProfileDAO;
import com.kartbay11111.domain.UserProfile;
import com.kartbay11111.dto.UserProfileDTO;
import com.kartbay11111.dto.UserProfileSearchDTO;
import com.kartbay11111.dto.UserProfilePageDTO;
import com.kartbay11111.dto.UserProfileConvertCriteriaDTO;
import com.kartbay11111.dto.common.RequestDTO;
import com.kartbay11111.dto.common.ResultDTO;
import com.kartbay11111.service.UserProfileService;
import com.kartbay11111.util.ControllerUtils;





@Service
public class UserProfileServiceImpl extends GenericServiceImpl<UserProfile, Integer> implements UserProfileService {

    private final static Logger logger = LoggerFactory.getLogger(UserProfileServiceImpl.class);

	@Autowired
	UserProfileDAO userProfileDao;

	


	@Override
	public GenericDAO<UserProfile, Integer> getDAO() {
		return (GenericDAO<UserProfile, Integer>) userProfileDao;
	}
	
	public List<UserProfile> findAll () {
		List<UserProfile> userProfiles = userProfileDao.findAll();
		
		return userProfiles;	
		
	}

	public ResultDTO addUserProfile(UserProfileDTO userProfileDTO, RequestDTO requestDTO) {

		UserProfile userProfile = new UserProfile();

		userProfile.setUserProfileId(userProfileDTO.getUserProfileId());


		userProfile.setFirstName(userProfileDTO.getFirstName());


		userProfile.setLastName(userProfileDTO.getLastName());


		userProfile.setAddress(userProfileDTO.getAddress());


		userProfile.setPhone(userProfileDTO.getPhone());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		userProfile = userProfileDao.save(userProfile);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<UserProfile> getAllUserProfiles(Pageable pageable) {
		return userProfileDao.findAll(pageable);
	}

	public Page<UserProfile> getAllUserProfiles(Specification<UserProfile> spec, Pageable pageable) {
		return userProfileDao.findAll(spec, pageable);
	}

	public ResponseEntity<UserProfilePageDTO> getUserProfiles(UserProfileSearchDTO userProfileSearchDTO) {
	
			Integer userProfileId = userProfileSearchDTO.getUserProfileId(); 
 			String firstName = userProfileSearchDTO.getFirstName(); 
 			String lastName = userProfileSearchDTO.getLastName(); 
 			String address = userProfileSearchDTO.getAddress(); 
 			String phone = userProfileSearchDTO.getPhone(); 
 			String sortBy = userProfileSearchDTO.getSortBy();
			String sortOrder = userProfileSearchDTO.getSortOrder();
			String searchQuery = userProfileSearchDTO.getSearchQuery();
			Integer page = userProfileSearchDTO.getPage();
			Integer size = userProfileSearchDTO.getSize();

	        Specification<UserProfile> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, userProfileId, "userProfileId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, firstName, "firstName"); 
			
			spec = ControllerUtils.andIfNecessary(spec, lastName, "lastName"); 
			
			spec = ControllerUtils.andIfNecessary(spec, address, "address"); 
			
			spec = ControllerUtils.andIfNecessary(spec, phone, "phone"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("firstName")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("lastName")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("address")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("phone")), "%" + searchQuery.toLowerCase() + "%") 
		));}
		
		Sort sort = Sort.unsorted();
		if (sortBy != null && !sortBy.isEmpty() && sortOrder != null && !sortOrder.isEmpty()) {
			if (sortOrder.equalsIgnoreCase("asc")) {
				sort = Sort.by(sortBy).ascending();
			} else if (sortOrder.equalsIgnoreCase("desc")) {
				sort = Sort.by(sortBy).descending();
			}
		}
		Pageable pageable = PageRequest.of(page, size, sort);

		Page<UserProfile> userProfiles = this.getAllUserProfiles(spec, pageable);
		
		//System.out.println(String.valueOf(userProfiles.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(userProfiles.getTotalPages()));
		
		List<UserProfile> userProfilesList = userProfiles.getContent();
		
		UserProfileConvertCriteriaDTO convertCriteria = new UserProfileConvertCriteriaDTO();
		List<UserProfileDTO> userProfileDTOs = this.convertUserProfilesToUserProfileDTOs(userProfilesList,convertCriteria);
		
		UserProfilePageDTO userProfilePageDTO = new UserProfilePageDTO();
		userProfilePageDTO.setUserProfiles(userProfileDTOs);
		userProfilePageDTO.setTotalElements(userProfiles.getTotalElements());
		return ResponseEntity.ok(userProfilePageDTO);
	}

	public List<UserProfileDTO> convertUserProfilesToUserProfileDTOs(List<UserProfile> userProfiles, UserProfileConvertCriteriaDTO convertCriteria) {
		
		List<UserProfileDTO> userProfileDTOs = new ArrayList<UserProfileDTO>();
		
		for (UserProfile userProfile : userProfiles) {
			userProfileDTOs.add(convertUserProfileToUserProfileDTO(userProfile,convertCriteria));
		}
		
		return userProfileDTOs;

	}
	
	public UserProfileDTO convertUserProfileToUserProfileDTO(UserProfile userProfile, UserProfileConvertCriteriaDTO convertCriteria) {
		
		UserProfileDTO userProfileDTO = new UserProfileDTO();
		
		userProfileDTO.setUserProfileId(userProfile.getUserProfileId());

	
		userProfileDTO.setFirstName(userProfile.getFirstName());

	
		userProfileDTO.setLastName(userProfile.getLastName());

	
		userProfileDTO.setAddress(userProfile.getAddress());

	
		userProfileDTO.setPhone(userProfile.getPhone());

	

		
		return userProfileDTO;
	}

	public ResultDTO updateUserProfile(UserProfileDTO userProfileDTO, RequestDTO requestDTO) {
		
		UserProfile userProfile = userProfileDao.getById(userProfileDTO.getUserProfileId());

		userProfile.setUserProfileId(ControllerUtils.setValue(userProfile.getUserProfileId(), userProfileDTO.getUserProfileId()));

		userProfile.setFirstName(ControllerUtils.setValue(userProfile.getFirstName(), userProfileDTO.getFirstName()));

		userProfile.setLastName(ControllerUtils.setValue(userProfile.getLastName(), userProfileDTO.getLastName()));

		userProfile.setAddress(ControllerUtils.setValue(userProfile.getAddress(), userProfileDTO.getAddress()));

		userProfile.setPhone(ControllerUtils.setValue(userProfile.getPhone(), userProfileDTO.getPhone()));



        userProfile = userProfileDao.save(userProfile);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public UserProfileDTO getUserProfileDTOById(Integer userProfileId) {
	
		UserProfile userProfile = userProfileDao.getById(userProfileId);
			
		
		UserProfileConvertCriteriaDTO convertCriteria = new UserProfileConvertCriteriaDTO();
		return(this.convertUserProfileToUserProfileDTO(userProfile,convertCriteria));
	}







}
