package com.microservice.rating.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "Rating")
@Data
public class RatingEntity {

	@Id
	@Column(name = "ID")
	private String id;

	@Column(name = "FEEDBACK")
	private String feedback;

	@Column(name = "RATING")
	private int rating;

	@Column(name = "USER_ID")
	private String userId;

	@Column(name = "HOTEL_ID")
	private String hotelId;
}
