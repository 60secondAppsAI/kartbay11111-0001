package com.kartbay11111.dao;

import java.util.List;

import com.kartbay11111.dao.GenericDAO;
import com.kartbay11111.domain.Payment;





public interface PaymentDAO extends GenericDAO<Payment, Integer> {
  
	List<Payment> findAll();
	






}


