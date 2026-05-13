package com.petpuja.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.petpuja.Utils.JwtUtil;
import com.petpuja.dto.LoginRequest;
import com.petpuja.dto.LoginResponse;
import com.petpuja.entities.Users;
import com.petpuja.repository.UserRepository;

@RestController
@CrossOrigin(origins = "*")
public class AuthController {
	@Autowired
	private UserRepository userRepository;
	@Autowired
	private JwtUtil jwtUtil;

	@PostMapping("/auth/register")
	public String registerUser(@RequestBody Users user) {

		Optional<Users> userExists = userRepository.findByEmail(user.getEmail());
		if (userExists.isEmpty()) {
			user.setRole(user.getRole());
			userRepository.save(user);
			return "user created successfully";
		}
		return "failed to add user";
	}
    

	@PostMapping("/auth/login")
	public ResponseEntity<LoginResponse> loginUser(@RequestBody LoginRequest loginRequest) {
		
		Optional<Users> useroptional = userRepository.findByEmail(loginRequest.getEmail());

		if (useroptional.isPresent()) {
			Users user = useroptional.get();
			if(user.getPassword().equals(loginRequest.getPassword())) {
				String token=jwtUtil.generateToken(user.getEmail(),user.getRole());
				
				return ResponseEntity.status(200).body(new LoginResponse("Login successful",token,user.getRole()));
			}else {
				return ResponseEntity.status(401).body(new LoginResponse("Invalid password",null,null));
			}
		
		} else {
			return ResponseEntity.status(404).body(new LoginResponse("User not found",null,null));

		}
	}

}
