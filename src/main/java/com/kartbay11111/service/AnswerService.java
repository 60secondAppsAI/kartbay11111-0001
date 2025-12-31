package com.kartbay11111.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.kartbay11111.domain.Answer;
import com.kartbay11111.dto.AnswerDTO;
import com.kartbay11111.dto.AnswerSearchDTO;
import com.kartbay11111.dto.AnswerPageDTO;
import com.kartbay11111.dto.AnswerConvertCriteriaDTO;
import com.kartbay11111.service.GenericService;
import com.kartbay11111.dto.common.RequestDTO;
import com.kartbay11111.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface AnswerService extends GenericService<Answer, Integer> {

	List<Answer> findAll();

	ResultDTO addAnswer(AnswerDTO answerDTO, RequestDTO requestDTO);

	ResultDTO updateAnswer(AnswerDTO answerDTO, RequestDTO requestDTO);

    Page<Answer> getAllAnswers(Pageable pageable);

    Page<Answer> getAllAnswers(Specification<Answer> spec, Pageable pageable);

	ResponseEntity<AnswerPageDTO> getAnswers(AnswerSearchDTO answerSearchDTO);
	
	List<AnswerDTO> convertAnswersToAnswerDTOs(List<Answer> answers, AnswerConvertCriteriaDTO convertCriteria);

	AnswerDTO getAnswerDTOById(Integer answerId);







}





