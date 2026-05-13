package com.petpuja.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.petpuja.entities.Users;
import com.petpuja.repository.UserRepository;

@RestController
@CrossOrigin(origins = "*")
public class UserController {
	@Autowired
	private UserRepository userRepository;
    @GetMapping("/auth/getAllOwners")
	public List<Users> getAllOwners() {
		List<Users> allOwners = userRepository.findByRole("owner");
		return allOwners;
	}
    @GetMapping("/auth/getAllUsers")
	public List<Users> getAllUsers() {
		List<Users> allUsers = userRepository.findByRole("user");
		return allUsers;
	}
    
    @GetMapping("/auth/owner-list")
  	public List<Users> findOwneWithoutRestaurant() {
  		List<Users> allUsers = userRepository.findOwnerWithoutRestaurant();
  		return allUsers;
  	}
    @GetMapping("/auth/owner/delivery-person")
     public List<Users> allDeliveryPerson() {
    	List<Users> allUsers=userRepository.findByRole("delivery_person");
    	return allUsers;
    }
}
