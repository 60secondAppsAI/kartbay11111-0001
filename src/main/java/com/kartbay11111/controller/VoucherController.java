package com.kartbay11111.controller;

import java.io.IOException;
import java.text.MessageFormat;
import java.util.List;
import java.util.ArrayList;


import com.kartbay11111.util.Util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.sql.Timestamp;
import java.util.Date;

import com.kartbay11111.domain.Voucher;
import com.kartbay11111.dto.VoucherDTO;
import com.kartbay11111.dto.VoucherSearchDTO;
import com.kartbay11111.dto.VoucherPageDTO;
import com.kartbay11111.service.VoucherService;
import com.kartbay11111.dto.common.RequestDTO;
import com.kartbay11111.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/voucher")
@RestController
public class VoucherController {

	private final static Logger logger = LoggerFactory.getLogger(VoucherController.class);

	@Autowired
	VoucherService voucherService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Voucher> getAll() {

		List<Voucher> vouchers = voucherService.findAll();
		
		return vouchers;	
	}

	@GetMapping(value = "/{voucherId}")
	@ResponseBody
	public VoucherDTO getVoucher(@PathVariable Integer voucherId) {
		
		return (voucherService.getVoucherDTOById(voucherId));
	}

 	@RequestMapping(value = "/addVoucher", method = RequestMethod.POST)
	public ResponseEntity<?> addVoucher(@RequestBody VoucherDTO voucherDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = voucherService.addVoucher(voucherDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/vouchers")
	public ResponseEntity<VoucherPageDTO> getVouchers(VoucherSearchDTO voucherSearchDTO) {
 
		return voucherService.getVouchers(voucherSearchDTO);
	}	

	@RequestMapping(value = "/updateVoucher", method = RequestMethod.POST)
	public ResponseEntity<?> updateVoucher(@RequestBody VoucherDTO voucherDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = voucherService.updateVoucher(voucherDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
