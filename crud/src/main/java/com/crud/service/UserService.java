package com.crud.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.crud.CrudApplication;
import com.crud.entity.UserEntity;
import com.crud.repository.UserRepository;

@Service
public class UserService {

    private final CrudApplication crudApplication;

	@Autowired
	private UserRepository userRepository;

    UserService(CrudApplication crudApplication) {
        this.crudApplication = crudApplication;
    }
	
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
	
	public UserEntity update(UserEntity userEntity) {
		return userRepository.save(userEntity);
	}
	
}
