package com.petpuja.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.petpuja.entities.MenuItem;
import com.petpuja.entities.Users;
import com.petpuja.repository.MenuItemRepository;
import com.petpuja.repository.UserRepository;

@RestController
@CrossOrigin(origins = "*")
public class MenuController {
	@Autowired
	private MenuItemRepository menuItemRepository;
    @Autowired
	private UserRepository userRepository;
	@GetMapping("/user/{rest_id}/menu")
	public List<MenuItem> getMenuByRestaurant(@PathVariable("rest_id") Integer restId) {

		return menuItemRepository.findByRestaurantRestId(restId);
	}

	@GetMapping("/owner/menu-items")
	public ResponseEntity<List<MenuItem>> getOwnerMenuItems(Authentication auth) {
		Users owner = userRepository.findByEmail(auth.getName()).orElseThrow(() -> new RuntimeException("Owner not found"));

		List<MenuItem> items = menuItemRepository.findMenuItemsByOwnerId(owner.getId());

		return ResponseEntity.ok(items);
	}
	@PutMapping("/owner/toggle-status/{item_id}")
	public String toggleMenuStatus(@PathVariable("item_id") Integer item_id,@RequestBody Map<String,Boolean> requestbody) {
		MenuItem item=menuItemRepository.findById(item_id).orElseThrow(()->new RuntimeException("Menu not found"));
		item.setAvailable(requestbody.get("available"));
		menuItemRepository.save(item);
		return "Changed Status Successfully";
	}
}
