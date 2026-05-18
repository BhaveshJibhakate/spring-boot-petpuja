package com.petpuja.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.petpuja.entity.MenuItem;
import com.petpuja.service.MenuService;

@RestController
@CrossOrigin(origins = "*")
public class MenuController {

    @Autowired
    private MenuService menuService;

    @GetMapping("/user/{rest_id}/menu")
    public List<MenuItem> getMenuByRestaurant(
            @PathVariable("rest_id") Integer restId) {

        return menuService.getMenuByRestaurant(restId);
    }

    @GetMapping("/owner/menu-items")
    public ResponseEntity<List<MenuItem>> getOwnerMenuItems(
            Authentication auth) {

        return menuService.getOwnerMenuItems(auth.getName());
    }

    @PutMapping("/owner/toggle-status/{item_id}")
    public String toggleMenuStatus(
            @PathVariable("item_id") Integer itemId,
            @RequestBody Map<String, Boolean> requestBody) {

        return menuService.toggleMenuStatus(itemId, requestBody);
    }
}