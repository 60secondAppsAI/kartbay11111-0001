package com.kartbay11111.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.kartbay11111.domain.Voucher;
import com.kartbay11111.dto.VoucherDTO;
import com.kartbay11111.dto.VoucherSearchDTO;
import com.kartbay11111.dto.VoucherPageDTO;
import com.kartbay11111.dto.VoucherConvertCriteriaDTO;
import com.kartbay11111.service.GenericService;
import com.kartbay11111.dto.common.RequestDTO;
import com.kartbay11111.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface VoucherService extends GenericService<Voucher, Integer> {

	List<Voucher> findAll();

	ResultDTO addVoucher(VoucherDTO voucherDTO, RequestDTO requestDTO);

	ResultDTO updateVoucher(VoucherDTO voucherDTO, RequestDTO requestDTO);

    Page<Voucher> getAllVouchers(Pageable pageable);

    Page<Voucher> getAllVouchers(Specification<Voucher> spec, Pageable pageable);

	ResponseEntity<VoucherPageDTO> getVouchers(VoucherSearchDTO voucherSearchDTO);
	
	List<VoucherDTO> convertVouchersToVoucherDTOs(List<Voucher> vouchers, VoucherConvertCriteriaDTO convertCriteria);

	VoucherDTO getVoucherDTOById(Integer voucherId);







}





