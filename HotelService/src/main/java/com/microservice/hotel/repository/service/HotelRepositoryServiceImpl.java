package com.microservice.hotel.repository.service;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.microservice.hotel.entity.HotelEntity;
import com.microservice.hotel.exception.ResourceNotFoundException;
import com.microservice.hotel.repository.HotelRepository;

@Service
public class HotelRepositoryServiceImpl implements HotelRepositoryService {

	@Autowired
	private HotelRepository hotelRepository;

	@Override
	public HotelEntity saveHotelDetails(HotelEntity hotelEntity) {
		String hotelId = UUID.randomUUID().toString();
		hotelEntity.setId(hotelId);
		return hotelRepository.saveAndFlush(hotelEntity);
	}

	@Override
	public HotelEntity getHotelById(String hotelId) {
		return hotelRepository.findById(hotelId)
				.orElseThrow(() -> new ResourceNotFoundException("Hotel not found with Id: " + hotelId));
	}

	@Override
	public List<HotelEntity> getAllHotels() {
		return hotelRepository.findAll();
	}

}
