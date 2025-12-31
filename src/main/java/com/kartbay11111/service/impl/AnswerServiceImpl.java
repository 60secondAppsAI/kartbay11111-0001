package com.kartbay11111.service.impl;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;



import com.kartbay11111.dao.GenericDAO;
import com.kartbay11111.service.GenericService;
import com.kartbay11111.service.impl.GenericServiceImpl;
import com.kartbay11111.dao.AnswerDAO;
import com.kartbay11111.domain.Answer;
import com.kartbay11111.dto.AnswerDTO;
import com.kartbay11111.dto.AnswerSearchDTO;
import com.kartbay11111.dto.AnswerPageDTO;
import com.kartbay11111.dto.AnswerConvertCriteriaDTO;
import com.kartbay11111.dto.common.RequestDTO;
import com.kartbay11111.dto.common.ResultDTO;
import com.kartbay11111.service.AnswerService;
import com.kartbay11111.util.ControllerUtils;





@Service
public class AnswerServiceImpl extends GenericServiceImpl<Answer, Integer> implements AnswerService {

    private final static Logger logger = LoggerFactory.getLogger(AnswerServiceImpl.class);

	@Autowired
	AnswerDAO answerDao;

	


	@Override
	public GenericDAO<Answer, Integer> getDAO() {
		return (GenericDAO<Answer, Integer>) answerDao;
	}
	
	public List<Answer> findAll () {
		List<Answer> answers = answerDao.findAll();
		
		return answers;	
		
	}

	public ResultDTO addAnswer(AnswerDTO answerDTO, RequestDTO requestDTO) {

		Answer answer = new Answer();

		answer.setAnswerId(answerDTO.getAnswerId());


		answer.setContent(answerDTO.getContent());


		answer.setAnswerDate(answerDTO.getAnswerDate());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		answer = answerDao.save(answer);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Answer> getAllAnswers(Pageable pageable) {
		return answerDao.findAll(pageable);
	}

	public Page<Answer> getAllAnswers(Specification<Answer> spec, Pageable pageable) {
		return answerDao.findAll(spec, pageable);
	}

	public ResponseEntity<AnswerPageDTO> getAnswers(AnswerSearchDTO answerSearchDTO) {
	
			Integer answerId = answerSearchDTO.getAnswerId(); 
 			String content = answerSearchDTO.getContent(); 
   			String sortBy = answerSearchDTO.getSortBy();
			String sortOrder = answerSearchDTO.getSortOrder();
			String searchQuery = answerSearchDTO.getSearchQuery();
			Integer page = answerSearchDTO.getPage();
			Integer size = answerSearchDTO.getSize();

	        Specification<Answer> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, answerId, "answerId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, content, "content"); 
			
 			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("content")), "%" + searchQuery.toLowerCase() + "%") 
		));}
		
		Sort sort = Sort.unsorted();
		if (sortBy != null && !sortBy.isEmpty() && sortOrder != null && !sortOrder.isEmpty()) {
			if (sortOrder.equalsIgnoreCase("asc")) {
				sort = Sort.by(sortBy).ascending();
			} else if (sortOrder.equalsIgnoreCase("desc")) {
				sort = Sort.by(sortBy).descending();
			}
		}
		Pageable pageable = PageRequest.of(page, size, sort);

		Page<Answer> answers = this.getAllAnswers(spec, pageable);
		
		//System.out.println(String.valueOf(answers.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(answers.getTotalPages()));
		
		List<Answer> answersList = answers.getContent();
		
		AnswerConvertCriteriaDTO convertCriteria = new AnswerConvertCriteriaDTO();
		List<AnswerDTO> answerDTOs = this.convertAnswersToAnswerDTOs(answersList,convertCriteria);
		
		AnswerPageDTO answerPageDTO = new AnswerPageDTO();
		answerPageDTO.setAnswers(answerDTOs);
		answerPageDTO.setTotalElements(answers.getTotalElements());
		return ResponseEntity.ok(answerPageDTO);
	}

	public List<AnswerDTO> convertAnswersToAnswerDTOs(List<Answer> answers, AnswerConvertCriteriaDTO convertCriteria) {
		
		List<AnswerDTO> answerDTOs = new ArrayList<AnswerDTO>();
		
		for (Answer answer : answers) {
			answerDTOs.add(convertAnswerToAnswerDTO(answer,convertCriteria));
		}
		
		return answerDTOs;

	}
	
	public AnswerDTO convertAnswerToAnswerDTO(Answer answer, AnswerConvertCriteriaDTO convertCriteria) {
		
		AnswerDTO answerDTO = new AnswerDTO();
		
		answerDTO.setAnswerId(answer.getAnswerId());

	
		answerDTO.setContent(answer.getContent());

	
		answerDTO.setAnswerDate(answer.getAnswerDate());

	

		
		return answerDTO;
	}

	public ResultDTO updateAnswer(AnswerDTO answerDTO, RequestDTO requestDTO) {
		
		Answer answer = answerDao.getById(answerDTO.getAnswerId());

		answer.setAnswerId(ControllerUtils.setValue(answer.getAnswerId(), answerDTO.getAnswerId()));

		answer.setContent(ControllerUtils.setValue(answer.getContent(), answerDTO.getContent()));

		answer.setAnswerDate(ControllerUtils.setValue(answer.getAnswerDate(), answerDTO.getAnswerDate()));



        answer = answerDao.save(answer);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public AnswerDTO getAnswerDTOById(Integer answerId) {
	
		Answer answer = answerDao.getById(answerId);
			
		
		AnswerConvertCriteriaDTO convertCriteria = new AnswerConvertCriteriaDTO();
		return(this.convertAnswerToAnswerDTO(answer,convertCriteria));
	}







}
