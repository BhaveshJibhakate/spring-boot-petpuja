package com.petpuja.service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.petpuja.entity.MenuItem;
import com.petpuja.entity.Users;
import com.petpuja.repository.MenuItemRepository;
import com.petpuja.repository.UserRepository;

@Service
public class MenuService {

    @Autowired
    private MenuItemRepository menuItemRepository;

    @Autowired
    private UserRepository userRepository;

    // GET MENU BY RESTAURANT
    public List<MenuItem> getMenuByRestaurant(Integer restId) {

        return menuItemRepository.findByRestaurantRestId(restId);
    }

    // GET OWNER MENU ITEMS
    public ResponseEntity<List<MenuItem>> getOwnerMenuItems(String email) {

        Users owner = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("Owner not found"));

        List<MenuItem> items =
                menuItemRepository.findMenuItemsByOwnerId(owner.getId());

        return ResponseEntity.ok(items);
    }

    // TOGGLE MENU STATUS
    public String toggleMenuStatus(
            Integer itemId,
            Map<String, Boolean> requestBody) {

        MenuItem item = menuItemRepository.findById(itemId)
                .orElseThrow(() ->
                        new RuntimeException("Menu not found"));

        item.setAvailable(requestBody.get("available"));

        menuItemRepository.save(item);

        return "Changed Status Successfully";
    }
}