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
import com.kartbay11111.dao.FavoritesDAO;
import com.kartbay11111.domain.Favorites;
import com.kartbay11111.dto.FavoritesDTO;
import com.kartbay11111.dto.FavoritesSearchDTO;
import com.kartbay11111.dto.FavoritesPageDTO;
import com.kartbay11111.dto.FavoritesConvertCriteriaDTO;
import com.kartbay11111.dto.common.RequestDTO;
import com.kartbay11111.dto.common.ResultDTO;
import com.kartbay11111.service.FavoritesService;
import com.kartbay11111.util.ControllerUtils;





@Service
public class FavoritesServiceImpl extends GenericServiceImpl<Favorites, Integer> implements FavoritesService {

    private final static Logger logger = LoggerFactory.getLogger(FavoritesServiceImpl.class);

	@Autowired
	FavoritesDAO favoritesDao;

	


	@Override
	public GenericDAO<Favorites, Integer> getDAO() {
		return (GenericDAO<Favorites, Integer>) favoritesDao;
	}
	
	public List<Favorites> findAll () {
		List<Favorites> favoritess = favoritesDao.findAll();
		
		return favoritess;	
		
	}

	public ResultDTO addFavorites(FavoritesDTO favoritesDTO, RequestDTO requestDTO) {

		Favorites favorites = new Favorites();

		favorites.setFavoritesId(favoritesDTO.getFavoritesId());


		favorites.setCreationDate(favoritesDTO.getCreationDate());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		favorites = favoritesDao.save(favorites);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Favorites> getAllFavoritess(Pageable pageable) {
		return favoritesDao.findAll(pageable);
	}

	public Page<Favorites> getAllFavoritess(Specification<Favorites> spec, Pageable pageable) {
		return favoritesDao.findAll(spec, pageable);
	}

	public ResponseEntity<FavoritesPageDTO> getFavoritess(FavoritesSearchDTO favoritesSearchDTO) {
	
			Integer favoritesId = favoritesSearchDTO.getFavoritesId(); 
   			String sortBy = favoritesSearchDTO.getSortBy();
			String sortOrder = favoritesSearchDTO.getSortOrder();
			String searchQuery = favoritesSearchDTO.getSearchQuery();
			Integer page = favoritesSearchDTO.getPage();
			Integer size = favoritesSearchDTO.getSize();

	        Specification<Favorites> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, favoritesId, "favoritesId"); 
			
 			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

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

		Page<Favorites> favoritess = this.getAllFavoritess(spec, pageable);
		
		//System.out.println(String.valueOf(favoritess.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(favoritess.getTotalPages()));
		
		List<Favorites> favoritessList = favoritess.getContent();
		
		FavoritesConvertCriteriaDTO convertCriteria = new FavoritesConvertCriteriaDTO();
		List<FavoritesDTO> favoritesDTOs = this.convertFavoritessToFavoritesDTOs(favoritessList,convertCriteria);
		
		FavoritesPageDTO favoritesPageDTO = new FavoritesPageDTO();
		favoritesPageDTO.setFavoritess(favoritesDTOs);
		favoritesPageDTO.setTotalElements(favoritess.getTotalElements());
		return ResponseEntity.ok(favoritesPageDTO);
	}

	public List<FavoritesDTO> convertFavoritessToFavoritesDTOs(List<Favorites> favoritess, FavoritesConvertCriteriaDTO convertCriteria) {
		
		List<FavoritesDTO> favoritesDTOs = new ArrayList<FavoritesDTO>();
		
		for (Favorites favorites : favoritess) {
			favoritesDTOs.add(convertFavoritesToFavoritesDTO(favorites,convertCriteria));
		}
		
		return favoritesDTOs;

	}
	
	public FavoritesDTO convertFavoritesToFavoritesDTO(Favorites favorites, FavoritesConvertCriteriaDTO convertCriteria) {
		
		FavoritesDTO favoritesDTO = new FavoritesDTO();
		
		favoritesDTO.setFavoritesId(favorites.getFavoritesId());

	
		favoritesDTO.setCreationDate(favorites.getCreationDate());

	

		
		return favoritesDTO;
	}

	public ResultDTO updateFavorites(FavoritesDTO favoritesDTO, RequestDTO requestDTO) {
		
		Favorites favorites = favoritesDao.getById(favoritesDTO.getFavoritesId());

		favorites.setFavoritesId(ControllerUtils.setValue(favorites.getFavoritesId(), favoritesDTO.getFavoritesId()));

		favorites.setCreationDate(ControllerUtils.setValue(favorites.getCreationDate(), favoritesDTO.getCreationDate()));



        favorites = favoritesDao.save(favorites);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public FavoritesDTO getFavoritesDTOById(Integer favoritesId) {
	
		Favorites favorites = favoritesDao.getById(favoritesId);
			
		
		FavoritesConvertCriteriaDTO convertCriteria = new FavoritesConvertCriteriaDTO();
		return(this.convertFavoritesToFavoritesDTO(favorites,convertCriteria));
	}







}
