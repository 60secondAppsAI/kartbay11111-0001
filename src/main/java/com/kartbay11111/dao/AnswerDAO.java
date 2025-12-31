package com.kartbay11111.dao;

import java.util.List;

import com.kartbay11111.dao.GenericDAO;
import com.kartbay11111.domain.Answer;





public interface AnswerDAO extends GenericDAO<Answer, Integer> {
  
	List<Answer> findAll();
	






}


