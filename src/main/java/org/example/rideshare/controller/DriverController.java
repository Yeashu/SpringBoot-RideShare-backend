package org.example.rideshare.controller;

import org.example.rideshare.model.Ride;
import org.example.rideshare.model.User;
import org.example.rideshare.repository.UserRepository;
import org.example.rideshare.service.RideService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/driver")
public class DriverController {

    @Autowired
    private RideService rideService;

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/rides/requests")
    public ResponseEntity<List<Ride>> getRequestedRides() {
        List<Ride> rides = rideService.getRequestedRides();
        return ResponseEntity.ok(rides);
    }

    @PostMapping("/rides/{id}/accept")
    public ResponseEntity<Ride> acceptRide(@PathVariable String id) {
        String username = getCurrentUsername();
        User driver = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Driver not found"));
        
        Ride ride = rideService.acceptRide(id, driver.getId());
        return ResponseEntity.ok(ride);
    }

    private String getCurrentUsername() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        return authentication.getName();
    }
}
