package com.microservice.rating.repository.service;

import java.util.List;

import com.microservice.rating.entity.RatingEntity;

public interface RatingRepositoryService {

	public RatingEntity saveRating(RatingEntity ratingEntity);

	public RatingEntity getRatingById(String ratingId);

	public List<RatingEntity> getAllRating();
	
	public List<RatingEntity> getRatingByUserId(String userId);
}
