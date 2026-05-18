package com.petpuja.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.petpuja.dto.RestaurantDto;
import com.petpuja.entity.Restaurant;
import com.petpuja.service.RestaurantService;

@RestController
@CrossOrigin(origins = "*")
public class RestaurantController {

    @Autowired
    private RestaurantService restaurantService;

    @GetMapping("/user/all-restaurants")
    public ResponseEntity<List<RestaurantDto>> allRestaurants() {

        return restaurantService.getAllRestaurants();
    }

    @PostMapping("/admin/add-restaurant")
    public ResponseEntity<String> addRestaurant(
            @RequestBody Restaurant restaurant) {

        return restaurantService.addRestaurant(restaurant);
    }
}