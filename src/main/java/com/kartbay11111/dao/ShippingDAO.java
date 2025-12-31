package com.kartbay11111.dao;

import java.util.List;

import com.kartbay11111.dao.GenericDAO;
import com.kartbay11111.domain.Shipping;





public interface ShippingDAO extends GenericDAO<Shipping, Integer> {
  
	List<Shipping> findAll();
	






}


