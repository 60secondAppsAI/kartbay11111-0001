package com.kartbay11111.dao;

import java.util.List;

import com.kartbay11111.dao.GenericDAO;
import com.kartbay11111.domain.UserProfile;





public interface UserProfileDAO extends GenericDAO<UserProfile, Integer> {
  
	List<UserProfile> findAll();
	






}


