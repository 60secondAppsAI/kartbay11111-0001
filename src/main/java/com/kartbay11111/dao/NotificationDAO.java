package com.kartbay11111.dao;

import java.util.List;

import com.kartbay11111.dao.GenericDAO;
import com.kartbay11111.domain.Notification;





public interface NotificationDAO extends GenericDAO<Notification, Integer> {
  
	List<Notification> findAll();
	






}


