package com.kartbay11111.dao;

import java.util.List;

import com.kartbay11111.dao.GenericDAO;
import com.kartbay11111.domain.Watchlist;





public interface WatchlistDAO extends GenericDAO<Watchlist, Integer> {
  
	List<Watchlist> findAll();
	






}


