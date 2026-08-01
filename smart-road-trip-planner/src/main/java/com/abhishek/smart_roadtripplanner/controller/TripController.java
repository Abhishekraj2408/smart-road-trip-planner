package com.abhishek.smart_roadtripplanner.controller;

import com.abhishek.smart_roadtripplanner.dto.TripResponseDTO;
import com.abhishek.smart_roadtripplanner.entity.Trip;
import com.abhishek.smart_roadtripplanner.service.TripService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/trip")
@CrossOrigin(origins = "http://localhost:3000")
public class TripController {

    private final TripService tripService;

    public TripController(TripService tripService) {
        this.tripService = tripService;
    }

    @PostMapping("/create")
    public TripResponseDTO createTrip(@RequestBody Trip trip) {

        return tripService.createTrip(trip);
    }
}
