package com.fitnessapp.fitness_app.service;

import java.util.List;

import javax.xml.crypto.URIDereferencer;

import org.springframework.stereotype.Service;

import com.fitnessapp.fitness_app.model.User;
import com.fitnessapp.fitness_app.repository.UserRepository;

@Service
public class UserService {
	
	private final UserRepository userRepository;
	
	public UserService(UserRepository userRepository) {
		this.userRepository = userRepository;
	}
	
	public List<User> getAllUsers() {
		return userRepository.findAll();
	}
	
	public User getUserById(Long id) {
		return userRepository.findById(id).orElseThrow();
	}
	
	public User saveUser(User user) {
		return userRepository.save(user);
	}
	
	public void deleteUser(Long id) {
		userRepository.deleteById(id);
	}
	
	public User updateUser(Long id, User userToUpdate) {
		User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
		
		user.setName(userToUpdate.getName());
		user.setLastName(userToUpdate.getLastName());
		user.setEmailaddress(userToUpdate.getEmailaddress());
		
		return userRepository.save(user);
	}
	
	

}
