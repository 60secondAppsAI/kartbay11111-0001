package com.kartbay11111.dao;

import java.util.List;

import com.kartbay11111.dao.GenericDAO;
import com.kartbay11111.domain.Voucher;





public interface VoucherDAO extends GenericDAO<Voucher, Integer> {
  
	List<Voucher> findAll();
	






}


