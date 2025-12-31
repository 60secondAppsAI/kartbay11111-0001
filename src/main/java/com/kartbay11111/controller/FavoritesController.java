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

import com.kartbay11111.domain.Favorites;
import com.kartbay11111.dto.FavoritesDTO;
import com.kartbay11111.dto.FavoritesSearchDTO;
import com.kartbay11111.dto.FavoritesPageDTO;
import com.kartbay11111.service.FavoritesService;
import com.kartbay11111.dto.common.RequestDTO;
import com.kartbay11111.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/favorites")
@RestController
public class FavoritesController {

	private final static Logger logger = LoggerFactory.getLogger(FavoritesController.class);

	@Autowired
	FavoritesService favoritesService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Favorites> getAll() {

		List<Favorites> favoritess = favoritesService.findAll();
		
		return favoritess;	
	}

	@GetMapping(value = "/{favoritesId}")
	@ResponseBody
	public FavoritesDTO getFavorites(@PathVariable Integer favoritesId) {
		
		return (favoritesService.getFavoritesDTOById(favoritesId));
	}

 	@RequestMapping(value = "/addFavorites", method = RequestMethod.POST)
	public ResponseEntity<?> addFavorites(@RequestBody FavoritesDTO favoritesDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = favoritesService.addFavorites(favoritesDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/favoritess")
	public ResponseEntity<FavoritesPageDTO> getFavoritess(FavoritesSearchDTO favoritesSearchDTO) {
 
		return favoritesService.getFavoritess(favoritesSearchDTO);
	}	

	@RequestMapping(value = "/updateFavorites", method = RequestMethod.POST)
	public ResponseEntity<?> updateFavorites(@RequestBody FavoritesDTO favoritesDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = favoritesService.updateFavorites(favoritesDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
