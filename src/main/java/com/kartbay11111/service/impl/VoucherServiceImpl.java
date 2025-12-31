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
import com.kartbay11111.dao.VoucherDAO;
import com.kartbay11111.domain.Voucher;
import com.kartbay11111.dto.VoucherDTO;
import com.kartbay11111.dto.VoucherSearchDTO;
import com.kartbay11111.dto.VoucherPageDTO;
import com.kartbay11111.dto.VoucherConvertCriteriaDTO;
import com.kartbay11111.dto.common.RequestDTO;
import com.kartbay11111.dto.common.ResultDTO;
import com.kartbay11111.service.VoucherService;
import com.kartbay11111.util.ControllerUtils;





@Service
public class VoucherServiceImpl extends GenericServiceImpl<Voucher, Integer> implements VoucherService {

    private final static Logger logger = LoggerFactory.getLogger(VoucherServiceImpl.class);

	@Autowired
	VoucherDAO voucherDao;

	


	@Override
	public GenericDAO<Voucher, Integer> getDAO() {
		return (GenericDAO<Voucher, Integer>) voucherDao;
	}
	
	public List<Voucher> findAll () {
		List<Voucher> vouchers = voucherDao.findAll();
		
		return vouchers;	
		
	}

	public ResultDTO addVoucher(VoucherDTO voucherDTO, RequestDTO requestDTO) {

		Voucher voucher = new Voucher();

		voucher.setVoucherId(voucherDTO.getVoucherId());


		voucher.setCode(voucherDTO.getCode());


		voucher.setDiscountValue(voucherDTO.getDiscountValue());


		voucher.setExpirationDate(voucherDTO.getExpirationDate());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		voucher = voucherDao.save(voucher);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Voucher> getAllVouchers(Pageable pageable) {
		return voucherDao.findAll(pageable);
	}

	public Page<Voucher> getAllVouchers(Specification<Voucher> spec, Pageable pageable) {
		return voucherDao.findAll(spec, pageable);
	}

	public ResponseEntity<VoucherPageDTO> getVouchers(VoucherSearchDTO voucherSearchDTO) {
	
			Integer voucherId = voucherSearchDTO.getVoucherId(); 
 			String code = voucherSearchDTO.getCode(); 
    			String sortBy = voucherSearchDTO.getSortBy();
			String sortOrder = voucherSearchDTO.getSortOrder();
			String searchQuery = voucherSearchDTO.getSearchQuery();
			Integer page = voucherSearchDTO.getPage();
			Integer size = voucherSearchDTO.getSize();

	        Specification<Voucher> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, voucherId, "voucherId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, code, "code"); 
			
			
 			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("code")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<Voucher> vouchers = this.getAllVouchers(spec, pageable);
		
		//System.out.println(String.valueOf(vouchers.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(vouchers.getTotalPages()));
		
		List<Voucher> vouchersList = vouchers.getContent();
		
		VoucherConvertCriteriaDTO convertCriteria = new VoucherConvertCriteriaDTO();
		List<VoucherDTO> voucherDTOs = this.convertVouchersToVoucherDTOs(vouchersList,convertCriteria);
		
		VoucherPageDTO voucherPageDTO = new VoucherPageDTO();
		voucherPageDTO.setVouchers(voucherDTOs);
		voucherPageDTO.setTotalElements(vouchers.getTotalElements());
		return ResponseEntity.ok(voucherPageDTO);
	}

	public List<VoucherDTO> convertVouchersToVoucherDTOs(List<Voucher> vouchers, VoucherConvertCriteriaDTO convertCriteria) {
		
		List<VoucherDTO> voucherDTOs = new ArrayList<VoucherDTO>();
		
		for (Voucher voucher : vouchers) {
			voucherDTOs.add(convertVoucherToVoucherDTO(voucher,convertCriteria));
		}
		
		return voucherDTOs;

	}
	
	public VoucherDTO convertVoucherToVoucherDTO(Voucher voucher, VoucherConvertCriteriaDTO convertCriteria) {
		
		VoucherDTO voucherDTO = new VoucherDTO();
		
		voucherDTO.setVoucherId(voucher.getVoucherId());

	
		voucherDTO.setCode(voucher.getCode());

	
		voucherDTO.setDiscountValue(voucher.getDiscountValue());

	
		voucherDTO.setExpirationDate(voucher.getExpirationDate());

	

		
		return voucherDTO;
	}

	public ResultDTO updateVoucher(VoucherDTO voucherDTO, RequestDTO requestDTO) {
		
		Voucher voucher = voucherDao.getById(voucherDTO.getVoucherId());

		voucher.setVoucherId(ControllerUtils.setValue(voucher.getVoucherId(), voucherDTO.getVoucherId()));

		voucher.setCode(ControllerUtils.setValue(voucher.getCode(), voucherDTO.getCode()));

		voucher.setDiscountValue(ControllerUtils.setValue(voucher.getDiscountValue(), voucherDTO.getDiscountValue()));

		voucher.setExpirationDate(ControllerUtils.setValue(voucher.getExpirationDate(), voucherDTO.getExpirationDate()));



        voucher = voucherDao.save(voucher);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public VoucherDTO getVoucherDTOById(Integer voucherId) {
	
		Voucher voucher = voucherDao.getById(voucherId);
			
		
		VoucherConvertCriteriaDTO convertCriteria = new VoucherConvertCriteriaDTO();
		return(this.convertVoucherToVoucherDTO(voucher,convertCriteria));
	}







}
