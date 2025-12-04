package com.microservice.hotel.repository.service;

import java.util.List;

import com.microservice.hotel.entity.HotelEntity;

public interface HotelRepositoryService {

	HotelEntity saveHotelDetails(HotelEntity hotelEntity);

	HotelEntity getHotelById(String hotelId);

	List<HotelEntity> getAllHotels();
}
