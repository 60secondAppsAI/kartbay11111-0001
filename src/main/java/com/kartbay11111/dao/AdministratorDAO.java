package com.kartbay11111.dao;

import java.util.List;

import com.kartbay11111.dao.GenericDAO;
import com.kartbay11111.domain.Administrator;





public interface AdministratorDAO extends GenericDAO<Administrator, Integer> {
  
	List<Administrator> findAll();
	






}


