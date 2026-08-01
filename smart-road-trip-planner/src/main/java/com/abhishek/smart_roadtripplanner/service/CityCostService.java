package com.abhishek.smart_roadtripplanner.service;

import com.abhishek.smart_roadtripplanner.entity.CityCost;
import com.abhishek.smart_roadtripplanner.repository.CityCostRepository;
import org.springframework.stereotype.Service;

@Service
public class CityCostService {

    private final CityCostRepository cityCostRepository;

    private static final double DEFAULT_HOTEL_COST = 1500;
    private static final double DEFAULT_FOOD_COST = 500;


    public CityCostService(CityCostRepository cityCostRepository) {
        this.cityCostRepository = cityCostRepository;
    }


    public CityCost getCityCost(String city) {

        CityCost cityCost =
                cityCostRepository.findByCityIgnoreCase(city);


        if(cityCost != null) {
            return cityCost;
        }


        // Default values if city not available

        CityCost defaultCost = new CityCost();

        defaultCost.setCity("Default");
        defaultCost.setHotelCostPerNight(DEFAULT_HOTEL_COST);
        defaultCost.setFoodCostPerPerson(DEFAULT_FOOD_COST);

        return defaultCost;
    }
}