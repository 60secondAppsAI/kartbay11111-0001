package com.kartbay11111.controller;

import java.io.IOException;
import java.text.MessageFormat;
import java.util.List;
import java.util.ArrayList;


import com.kartbay11111.util.Util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.sql.Timestamp;
import java.util.Date;

import com.kartbay11111.domain.Answer;
import com.kartbay11111.dto.AnswerDTO;
import com.kartbay11111.dto.AnswerSearchDTO;
import com.kartbay11111.dto.AnswerPageDTO;
import com.kartbay11111.service.AnswerService;
import com.kartbay11111.dto.common.RequestDTO;
import com.kartbay11111.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/answer")
@RestController
public class AnswerController {

	private final static Logger logger = LoggerFactory.getLogger(AnswerController.class);

	@Autowired
	AnswerService answerService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Answer> getAll() {

		List<Answer> answers = answerService.findAll();
		
		return answers;	
	}

	@GetMapping(value = "/{answerId}")
	@ResponseBody
	public AnswerDTO getAnswer(@PathVariable Integer answerId) {
		
		return (answerService.getAnswerDTOById(answerId));
	}

 	@RequestMapping(value = "/addAnswer", method = RequestMethod.POST)
	public ResponseEntity<?> addAnswer(@RequestBody AnswerDTO answerDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = answerService.addAnswer(answerDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/answers")
	public ResponseEntity<AnswerPageDTO> getAnswers(AnswerSearchDTO answerSearchDTO) {
 
		return answerService.getAnswers(answerSearchDTO);
	}	

	@RequestMapping(value = "/updateAnswer", method = RequestMethod.POST)
	public ResponseEntity<?> updateAnswer(@RequestBody AnswerDTO answerDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = answerService.updateAnswer(answerDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
