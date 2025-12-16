package com.restaurant.controller;

import com.restaurant.dto.AvailabilityDTO;
import com.restaurant.service.AvailabilityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/availability")
@CrossOrigin(origins = "*", maxAge = 3600)
public class AvailabilityController {
    
    @Autowired
    private AvailabilityService availabilityService;

    @GetMapping("/check")
    public ResponseEntity<List<AvailabilityDTO>> checkAvailability(
            @RequestParam Long restaurantId,
            @RequestParam String reservationDateTime,
            @RequestParam Integer numberOfGuests) {
        
        LocalDateTime dateTime = LocalDateTime.parse(reservationDateTime);
        List<AvailabilityDTO> availability = availabilityService.checkAvailability(
                restaurantId,
                dateTime,
                numberOfGuests
        );
        
        // log.info("Availability checked for restaurant: {}", restaurantId);
        return ResponseEntity.ok(availability);
    }
}
