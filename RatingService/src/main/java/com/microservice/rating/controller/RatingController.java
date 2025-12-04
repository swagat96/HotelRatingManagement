package com.microservice.rating.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.microservice.rating.entity.RatingEntity;
import com.microservice.rating.repository.service.RatingRepositoryService;

@RestController
@RequestMapping("/rating")
public class RatingController {

	@Autowired
	private RatingRepositoryService ratingRepositoryService;

	@PostMapping
	public ResponseEntity<RatingEntity> saveRatingDetails(@RequestBody RatingEntity ratingEntity) {
		RatingEntity saveRating = ratingRepositoryService.saveRating(ratingEntity);
		return ResponseEntity.status(HttpStatus.CREATED).body(saveRating);
	}

	@GetMapping("/{ratingId}")
	public ResponseEntity<RatingEntity> getRatingDetailsById(@PathVariable("ratingId") String ratingId) {
		RatingEntity ratingDeatils = ratingRepositoryService.getRatingById(ratingId);
		return ResponseEntity.status(HttpStatus.OK).body(ratingDeatils);
	}

	@GetMapping
	public ResponseEntity<List<RatingEntity>> getAllRatingDetails() {
		List<RatingEntity> allRating = ratingRepositoryService.getAllRating();
		return ResponseEntity.status(HttpStatus.OK).body(allRating);
	}
	
	@GetMapping("/user/{userId}")
	public ResponseEntity<List<RatingEntity>> getRatingDetailsByUserId(@PathVariable("userId") String userId) {
		List<RatingEntity> ratingDeatils = ratingRepositoryService.getRatingByUserId(userId);
		return ResponseEntity.status(HttpStatus.OK).body(ratingDeatils);
	}
}
