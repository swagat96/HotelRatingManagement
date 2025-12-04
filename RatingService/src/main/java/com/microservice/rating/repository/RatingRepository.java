package com.microservice.rating.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.microservice.rating.entity.RatingEntity;

public interface RatingRepository extends JpaRepository<RatingEntity, String> {

	@Query("from RatingEntity re where re.userId=:userId")
	public List<RatingEntity> getRatingByUserId(@Param("userId") String userId);
}
