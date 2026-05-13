package com.petpuja.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.petpuja.dto.RestaurantDto;
import com.petpuja.entities.Restaurant;
import com.petpuja.entities.Users;
import com.petpuja.repository.RestaurantRepository;
import com.petpuja.repository.UserRepository;

@RestController
@CrossOrigin(origins = "*")
public class RestaurantController {
	@Autowired
	private RestaurantRepository restaurantRepository;
    @Autowired
    private UserRepository userRepository;
	@GetMapping("/user/all-restaurants")
	public ResponseEntity<List<RestaurantDto>> allRestaurants() {
		List<RestaurantDto> allresto = restaurantRepository.findAll().stream()
				.map(r -> new RestaurantDto(r.getRestId(), r.getName(), r.getPhone(), r.getAddress(), r.getRating(),
						r.getImage(),r.getIs_accepting_orders(),r.getOwner().getName()))
				.toList();
		return ResponseEntity.ok(allresto);
	}
	
	@PostMapping("/admin/add-restaurant")
	public ResponseEntity<String> addRestaurant(@RequestBody Restaurant restaurant) {
		Users user=userRepository.findById(restaurant.getOwner().getId()).orElseThrow();
		restaurant.setIs_accepting_orders(true);
        restaurant.setOwner(user);
		return ResponseEntity.ok("Added Restaurant Successfully");
	}
	

}
