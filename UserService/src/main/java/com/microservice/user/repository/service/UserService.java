package com.microservice.user.repository.service;

import java.util.List;

import com.microservice.user.entity.UserEntity;

public interface UserService {
	UserEntity saveUser(UserEntity userEntity);

	List<UserEntity> getAllUsers();

	UserEntity getUser(String userId);
}
