package com.restaurant.controller;

import com.restaurant.dto.RestaurantDTO;
import com.restaurant.service.RestaurantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/restaurants")
@CrossOrigin(origins = "*", maxAge = 3600)
public class RestaurantController {
    
    @Autowired
    private RestaurantService restaurantService;

    @GetMapping
    public ResponseEntity<List<RestaurantDTO>> getAllRestaurants() {
        List<RestaurantDTO> restaurants = restaurantService.getAllRestaurants();
        return ResponseEntity.ok(restaurants);
    }

    @GetMapping("/{id}")
    public ResponseEntity<RestaurantDTO> getRestaurant(@PathVariable Long id) {
        RestaurantDTO restaurant = restaurantService.getRestaurantById(id);
        return ResponseEntity.ok(restaurant);
    }

    @GetMapping("/search/name")
    public ResponseEntity<List<RestaurantDTO>> searchByName(@RequestParam String name) {
        List<RestaurantDTO> restaurants = restaurantService.searchByName(name);
        return ResponseEntity.ok(restaurants);
    }

    @GetMapping("/search/cuisine")
    public ResponseEntity<List<RestaurantDTO>> searchByCuisine(@RequestParam String cuisine) {
        List<RestaurantDTO> restaurants = restaurantService.searchByCuisine(cuisine);
        return ResponseEntity.ok(restaurants);
    }

    @PostMapping
    public ResponseEntity<RestaurantDTO> createRestaurant(@RequestBody RestaurantDTO restaurantDTO) {
        RestaurantDTO restaurant = restaurantService.createRestaurant(restaurantDTO);
        // Logging: Restaurant created
        return ResponseEntity.status(HttpStatus.CREATED).body(restaurant);
    }
}
