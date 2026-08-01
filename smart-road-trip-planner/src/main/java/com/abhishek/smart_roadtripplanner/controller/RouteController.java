package com.abhishek.smart_roadtripplanner.controller;

import com.abhishek.smart_roadtripplanner.client.OpenRouteServiceClient;
import com.abhishek.smart_roadtripplanner.dto.RouteRequest;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/route")
public class RouteController {

    private final OpenRouteServiceClient openRouteServiceClient;

    public RouteController(OpenRouteServiceClient openRouteServiceClient) {
        this.openRouteServiceClient = openRouteServiceClient;
    }

    @PostMapping("/distance")
    public double getDistance(@RequestBody RouteRequest request) {

        return openRouteServiceClient.getDistance(
                request.getSource(),
                request.getDestination()
        );
    }
}