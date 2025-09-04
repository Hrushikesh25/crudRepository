package com.crud.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.crud.entity.UserEntity;
import com.crud.repository.UserRepository;

@Service
public class UserService {

	@Autowired
	private UserRepository userRepository;
	
	public List<UserEntity> getAll(UserEntity userEntity) {
		return userRepository.findAll();
	}
	
	public UserEntity getById(Long id) {
		return userRepository.findById(id).get();
	}
	
	public void delete(Long id) {
		userRepository.deleteById(id);
	}
	
	public UserEntity create(UserEntity userEntity) {
		return userRepository.save(userEntity);
	}
	
}
