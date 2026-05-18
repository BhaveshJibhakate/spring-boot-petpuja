package com.petpuja.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.petpuja.Utils.JwtUtil;
import com.petpuja.dto.LoginRequest;
import com.petpuja.dto.LoginResponse;
import com.petpuja.dto.UserResponse;
import com.petpuja.entity.Users;
import com.petpuja.repository.UserRepository;

@Service
public class AuthService {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private JwtUtil jwtUtil;

	@Autowired
	private PasswordEncoder passwordEncoder;

	// REGISTER
	public String registerUser(Users user) {

		Optional<Users> userExists = userRepository.findByEmail(user.getEmail());

		if (userExists.isEmpty()) {

			user.setPassword(passwordEncoder.encode(user.getPassword()));
            user.setRole("user");
			userRepository.save(user);

			return "User created successfully";
		}

		return "User already exists";
	}

	// LOGIN
	public ResponseEntity<LoginResponse> loginUser(LoginRequest loginRequest) {

		Optional<Users> userOptional = userRepository.findByEmail(loginRequest.getEmail());

		if (userOptional.isPresent()) {

			Users user = userOptional.get();

			// CORRECT PASSWORD CHECK
			if (passwordEncoder.matches(loginRequest.getPassword(), user.getPassword())) {

				String token = jwtUtil.generateToken(user.getEmail(), user.getRole());
                UserResponse userinfo=new UserResponse(user.getName(),user.getEmail(),user.getRole());
				return ResponseEntity.status(200).body(new LoginResponse("Login successful", token, user.getRole(),userinfo));

			} else {

				return ResponseEntity.status(401).body(new LoginResponse("Invalid password", null, null,null));
			}

		} else {

			return ResponseEntity.status(404).body(new LoginResponse("User not found", null, null,null));
		}
	}
}