package com.petpuja.Utils;

import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import com.petpuja.entities.Users;
import com.petpuja.repository.UserRepository;

@Component
public class CustomUserDetails implements UserDetailsService {
	@Autowired
	private UserRepository userRepository;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Users user = userRepository.findByEmail(username)
				.orElseThrow(() -> new UsernameNotFoundException("User not found"));

		SimpleGrantedAuthority authority = new SimpleGrantedAuthority("ROLE_" + user.getRole().toUpperCase());
		System.out.println("ROLE: " + user.getRole());
		System.out.println("AUTHORITY SET: " + authority);

		return new org.springframework.security.core.userdetails.User(user.getEmail(), user.getPassword(),
				Collections.singletonList(authority));
		// this method will return object like new User("test@example.com",
		// "$2a$10$...", List.of(new SimpleGrantedAuthority("ROLE_USER")));

	}

}
