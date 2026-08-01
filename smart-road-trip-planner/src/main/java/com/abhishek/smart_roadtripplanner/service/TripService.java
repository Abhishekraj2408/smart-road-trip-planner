package com.abhishek.smart_roadtripplanner.service;

import com.abhishek.smart_roadtripplanner.client.OpenRouteServiceClient;
import com.abhishek.smart_roadtripplanner.dto.TripResponseDTO;
import com.abhishek.smart_roadtripplanner.dto.WeatherResponseDTO;
import com.abhishek.smart_roadtripplanner.entity.CityCost;
import com.abhishek.smart_roadtripplanner.entity.Trip;
import com.abhishek.smart_roadtripplanner.repository.TripRepository;
import org.springframework.stereotype.Service;

import java.time.temporal.ChronoUnit;

@Service
public class TripService {

    private final TripRepository tripRepository;
    private final OpenRouteServiceClient openRouteServiceClient;
    private final CityCostService cityCostService;
    private final WeatherService weatherService;

    public TripService(TripRepository tripRepository,
                       OpenRouteServiceClient openRouteServiceClient,
                       CityCostService cityCostService,
                       WeatherService weatherService) {

        this.tripRepository = tripRepository;
        this.openRouteServiceClient = openRouteServiceClient;
        this.cityCostService = cityCostService;
        this.weatherService = weatherService;
    }

    public TripResponseDTO createTrip(Trip trip) {

        // Calculate distance automatically
        double distance = openRouteServiceClient.getDistance(
                trip.getSource(),
                trip.getDestination()
        );

        trip.setDistance(distance);

// Calculate Estimated Travel Time
        double averageSpeed = 60.0; // km/h

        double travelHours = distance / averageSpeed;

        int hours = (int) travelHours;

        int minutes = (int) ((travelHours - hours) * 60);

        String estimatedTravelTime =
                hours + " Hours " + minutes + " Minutes";

// Save trip
        Trip savedTrip = tripRepository.save(trip);

        // Fuel calculation
        double fuelNeeded =
                savedTrip.getDistance() / savedTrip.getMileage();

        double fuelCost =
                fuelNeeded * savedTrip.getFuelPrice();

        // Trip days
        long tripDays =
                ChronoUnit.DAYS.between(
                        savedTrip.getStartDate(),
                        savedTrip.getEndDate()
                );

        if (tripDays <= 0) {
            tripDays = 1;
        }

        // Get city costs
        CityCost cityCost =
                cityCostService.getCityCost(
                        savedTrip.getDestination()
                );

        double hotelCost =
                cityCost.getHotelCostPerNight() * tripDays;

        double foodCost =
                cityCost.getFoodCostPerPerson()
                        * savedTrip.getTravelers()
                        * tripDays;

        // Total expense
        double totalExpense =
                fuelCost + hotelCost + foodCost;

        double remainingBudget =
                savedTrip.getBudget() - totalExpense;

        String budgetStatus;
        double additionalBudgetRequired = 0;

        if (remainingBudget < 0) {

            additionalBudgetRequired =
                    Math.abs(remainingBudget);

            remainingBudget = 0;

            budgetStatus = "Insufficient Budget";

        } else {

            budgetStatus = "Budget is Sufficient";
        }

        // Vehicle Recommendation
        String vehicleRecommendation;

        if (savedTrip.getTravelers() <= 2) {

            vehicleRecommendation = "Bike";

        } else if (savedTrip.getTravelers() <= 5) {

            vehicleRecommendation = "Car";

        } else {

            vehicleRecommendation = "SUV";
        }

        // Weather
        WeatherResponseDTO weather =
                weatherService.getWeather(
                        savedTrip.getDestination()
                );

        // Response
        TripResponseDTO response =
                new TripResponseDTO();

        response.setSource(savedTrip.getSource());
        response.setDestination(savedTrip.getDestination());

        response.setDistance(savedTrip.getDistance());

        response.setFuelNeeded(fuelNeeded);
        response.setFuelCost(fuelCost);

        response.setHotelCost(hotelCost);
        response.setFoodCost(foodCost);

        response.setTotalExpense(totalExpense);

        response.setRemainingBudget(remainingBudget);

        response.setBudgetStatus(budgetStatus);

        response.setAdditionalBudgetRequired(
                additionalBudgetRequired
        );

        response.setTripDays(tripDays);

        response.setEstimatedTravelTime(
                estimatedTravelTime
        );

        response.setVehicleRecommendation(
                vehicleRecommendation
        );

        // Weather Details
        response.setTemperature(
                weather.getTemperature()
        );

        response.setWeather(
                weather.getWeather()
        );

        response.setClothingSuggestions(
                weather.getClothingSuggestions()
        );

        // Cost Source
        if(cityCost.getCity().equalsIgnoreCase("Default")){

            response.setCostSource("Default Values");

        }else{

            response.setCostSource("Database");
        }
        StringBuilder summary = new StringBuilder();

        summary.append("Your trip from ")
                .append(savedTrip.getSource())
                .append(" to ")
                .append(savedTrip.getDestination())
                .append(" is approximately ")
                .append(String.format("%.2f", savedTrip.getDistance()))
                .append(" km and will take around ")
                .append(response.getEstimatedTravelTime())
                .append(". ");

        summary.append("The expected weather at the destination is ")
                .append(response.getWeather())
                .append(" with a temperature of ")
                .append(response.getTemperature())
                .append("°C. ");

        summary.append("Recommended clothing: ")
                .append(String.join(", ", response.getClothingSuggestions()))
                .append(". ");

        summary.append("The estimated total trip expense is ₹")
                .append(String.format("%.2f", totalExpense))
                .append(". ");

        if ("Sufficient Budget".equals(response.getBudgetStatus())) {

            summary.append("Your budget is sufficient. You will have ₹")
                    .append(String.format("%.2f", response.getRemainingBudget()))
                    .append(" remaining after the trip.");

        } else {

            summary.append("Your budget is insufficient. You need an additional ₹")
                    .append(String.format("%.2f", response.getAdditionalBudgetRequired()))
                    .append(".");
        }

        summary.append(" Recommended vehicle: ")
                .append(response.getVehicleRecommendation())
                .append(".");

        response.setTripSummary(summary.toString());
        return response;
    }
}