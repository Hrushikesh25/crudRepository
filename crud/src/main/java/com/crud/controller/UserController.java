package com.crud.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.crud.entity.UserEntity;
import com.crud.repository.UserRepository;
import com.crud.service.UserService;

@RestController
public class UserController {

    private final UserRepository userRepository;

	@Autowired
	private UserService userService;

    UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

	@GetMapping("all")
	public List<UserEntity> getall(UserEntity userEntity) {
		return userService.getAll(userEntity);
	}

	@GetMapping("id/{id}")
	public UserEntity getById(@PathVariable Long id) {
		return userService.getById(id);
	}

	@PostMapping("create")
	public UserEntity create(@RequestBody UserEntity userEntity) {
		return userService.create(userEntity);
	}

	@DeleteMapping("delete/{id}")
	public void delete(@PathVariable Long id) {
		userService.delete(id);
	}
	
	@PutMapping("update/{id}")
	public UserEntity update(@PathVariable Long id, @RequestBody UserEntity userEntity) {
		userEntity.setId(id);
		return userService.update(userEntity);
	}

}
