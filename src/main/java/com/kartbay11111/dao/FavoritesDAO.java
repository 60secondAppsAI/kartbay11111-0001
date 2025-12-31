package com.kartbay11111.dao;

import java.util.List;

import com.kartbay11111.dao.GenericDAO;
import com.kartbay11111.domain.Favorites;





public interface FavoritesDAO extends GenericDAO<Favorites, Integer> {
  
	List<Favorites> findAll();
	






}


