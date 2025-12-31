package com.kartbay11111.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.kartbay11111.domain.Question;
import com.kartbay11111.dto.QuestionDTO;
import com.kartbay11111.dto.QuestionSearchDTO;
import com.kartbay11111.dto.QuestionPageDTO;
import com.kartbay11111.dto.QuestionConvertCriteriaDTO;
import com.kartbay11111.service.GenericService;
import com.kartbay11111.dto.common.RequestDTO;
import com.kartbay11111.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface QuestionService extends GenericService<Question, Integer> {

	List<Question> findAll();

	ResultDTO addQuestion(QuestionDTO questionDTO, RequestDTO requestDTO);

	ResultDTO updateQuestion(QuestionDTO questionDTO, RequestDTO requestDTO);

    Page<Question> getAllQuestions(Pageable pageable);

    Page<Question> getAllQuestions(Specification<Question> spec, Pageable pageable);

	ResponseEntity<QuestionPageDTO> getQuestions(QuestionSearchDTO questionSearchDTO);
	
	List<QuestionDTO> convertQuestionsToQuestionDTOs(List<Question> questions, QuestionConvertCriteriaDTO convertCriteria);

	QuestionDTO getQuestionDTOById(Integer questionId);







}





