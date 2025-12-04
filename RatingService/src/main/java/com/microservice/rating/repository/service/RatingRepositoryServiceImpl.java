package com.microservice.rating.repository.service;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.microservice.rating.entity.RatingEntity;
import com.microservice.rating.exception.ResourceNotFoundException;
import com.microservice.rating.repository.RatingRepository;

@Service
public class RatingRepositoryServiceImpl implements RatingRepositoryService {

	@Autowired
	private RatingRepository ratingRepository;

	@Override
	public RatingEntity saveRating(RatingEntity ratingEntity) {
		String ratingId = UUID.randomUUID().toString();
		ratingEntity.setId(ratingId);
		return ratingRepository.saveAndFlush(ratingEntity);
	}

	@Override
	public RatingEntity getRatingById(String ratingId) {
		return ratingRepository.findById(ratingId)
				.orElseThrow(() -> new ResourceNotFoundException("Rating Details Not Found for Id: " + ratingId));
	}

	@Override
	public List<RatingEntity> getAllRating() {
		return ratingRepository.findAll();
	}

	@Override
	public List<RatingEntity> getRatingByUserId(String userId) {
		return ratingRepository.getRatingByUserId(userId);
	}

}
