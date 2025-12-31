package com.kartbay11111.dao;

import java.util.List;

import com.kartbay11111.dao.GenericDAO;
import com.kartbay11111.domain.Question;





public interface QuestionDAO extends GenericDAO<Question, Integer> {
  
	List<Question> findAll();
	






}


