package com.kartbay11111.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.kartbay11111.domain.Favorites;
import com.kartbay11111.dto.FavoritesDTO;
import com.kartbay11111.dto.FavoritesSearchDTO;
import com.kartbay11111.dto.FavoritesPageDTO;
import com.kartbay11111.dto.FavoritesConvertCriteriaDTO;
import com.kartbay11111.service.GenericService;
import com.kartbay11111.dto.common.RequestDTO;
import com.kartbay11111.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface FavoritesService extends GenericService<Favorites, Integer> {

	List<Favorites> findAll();

	ResultDTO addFavorites(FavoritesDTO favoritesDTO, RequestDTO requestDTO);

	ResultDTO updateFavorites(FavoritesDTO favoritesDTO, RequestDTO requestDTO);

    Page<Favorites> getAllFavoritess(Pageable pageable);

    Page<Favorites> getAllFavoritess(Specification<Favorites> spec, Pageable pageable);

	ResponseEntity<FavoritesPageDTO> getFavoritess(FavoritesSearchDTO favoritesSearchDTO);
	
	List<FavoritesDTO> convertFavoritessToFavoritesDTOs(List<Favorites> favoritess, FavoritesConvertCriteriaDTO convertCriteria);

	FavoritesDTO getFavoritesDTOById(Integer favoritesId);







}





