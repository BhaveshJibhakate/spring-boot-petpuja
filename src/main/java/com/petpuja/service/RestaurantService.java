package com.petpuja.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.petpuja.dto.RestaurantDto;
import com.petpuja.entity.Restaurant;
import com.petpuja.entity.Users;
import com.petpuja.repository.RestaurantRepository;
import com.petpuja.repository.UserRepository;

@Service
public class RestaurantService {

	@Autowired
	private RestaurantRepository restaurantRepository;

	@Autowired
	private UserRepository userRepository;

	// GET ALL RESTAURANTS
	public ResponseEntity<List<RestaurantDto>> getAllRestaurants() {

		List<RestaurantDto> allRestaurants = restaurantRepository.findAll().stream()
				.map(r -> new RestaurantDto(r.getRestId(), r.getName(), r.getPhone(), r.getAddress(), r.getRating(),
						r.getImage(), r.getIs_accepting_orders(), r.getOwner().getName()))
				.toList();

		return ResponseEntity.ok(allRestaurants);
	}

	// ADD RESTAURANT
	public ResponseEntity<String> addRestaurant(Restaurant restaurant) {

		Users user = userRepository.findById(restaurant.getOwner().getId())
				.orElseThrow(() -> new RuntimeException("Owner not found"));

		restaurant.setIs_accepting_orders(true);

		restaurant.setOwner(user);

		// IMPORTANT
		restaurantRepository.save(restaurant);

		return ResponseEntity.ok("Added Restaurant Successfully");
	}
}