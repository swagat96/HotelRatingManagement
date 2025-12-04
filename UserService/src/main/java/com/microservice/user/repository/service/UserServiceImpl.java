package com.microservice.user.repository.service;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.microservice.user.entity.Hotel;
import com.microservice.user.entity.Rating;
import com.microservice.user.entity.UserEntity;
import com.microservice.user.exception.ResourceNotFoundException;
import com.microservice.user.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private RestTemplate restTemplate;
	
	@Autowired
	private HotelServiceFiegnClient hotelServiceFiegnClient;
	
	@Autowired
	private RedisService redisService;

	@Override
	public UserEntity saveUser(UserEntity userEntity) {
		String randomUserId = UUID.randomUUID().toString();
		userEntity.setUserId(randomUserId);
		return userRepository.save(userEntity);
	}

	@Override
	public List<UserEntity> getAllUsers() {
		List<UserEntity> allUsers = userRepository.findAll();

		return allUsers.stream().map(user -> {
				Rating[] ratingDetails = restTemplate.getForObject("http://localhost:8083/rating/user/" + user.getUserId(),
						Rating[].class);
				List<Rating> ratingList = Arrays.stream(ratingDetails).toList();
				List<Rating> ratingDetailsList = ratingList.stream().map(rating -> {
					ResponseEntity<Hotel> hotelEntity = restTemplate
							.getForEntity("http://localhost:8082/hotel/" + rating.getHotelId(), Hotel.class);
					Hotel hotel = hotelEntity.getBody();
					rating.setHotel(hotel);
					return rating;
				}).toList();
				user.setRatings(ratingDetailsList);
				return user;
			}).toList();
	}

	/*@Override
	public UserEntity getUser(String userId) {
		UserEntity userEntity = userRepository.findById(userId).orElseThrow(
				() -> new ResourceNotFoundException("User with give Id is not present in server" + userId));
		Rating[] ratingDetails = restTemplate.getForObject("http://RATING-SERVICE/rating/user/" + userId,
				Rating[].class);

		if (null != ratingDetails && ratingDetails.length > 0) {
			List<Rating> ratingDetailsList = Arrays.stream(ratingDetails).toList();
			List<Rating> ratingList = ratingDetailsList.stream().map(rating -> {
				ResponseEntity<Hotel> forEntity = restTemplate
						.getForEntity("http://HOTEL-SERVICE/hotel/" + rating.getHotelId(), Hotel.class);
				Hotel hotel = forEntity.getBody();
				rating.setHotel(hotel);
				return rating;
			}).toList();

			userEntity.setRatings(ratingList);
		}

		return userEntity;
	}*/
	
	//@Cacheable(value="userretrive")
	@Override
	public UserEntity getUser(String userId) {
		UserEntity userEntity = userRepository.findById(userId).orElseThrow(
				() -> new ResourceNotFoundException("User with give Id is not present in server" + userId));
		Rating[] ratingDetails = null;
		Rating[] ratecache = redisService.get(userId, Rating[].class);
		
		if (ratecache != null) {
			ratingDetails = ratecache;
		} else {
			ratingDetails = restTemplate.getForObject("http://RATING-SERVICE/rating/user/" + userId, Rating[].class);
			redisService.set(userId, ratingDetails, 60);
		}
		
		if (null != ratingDetails && ratingDetails.length > 0) {
			List<Rating> ratingDetailsList = Arrays.stream(ratingDetails).toList();
			
			List<Rating> ratingList = ratingDetailsList.stream().map(rating -> {
				
				Hotel hotel  = hotelServiceFiegnClient.getHotels(rating.getHotelId());
				
				//Hotel hotel = forEntity.getBody();
				rating.setHotel(hotel);
				return rating;
			}).toList();

			userEntity.setRatings(ratingList);
		}

		return userEntity;
	}

}
