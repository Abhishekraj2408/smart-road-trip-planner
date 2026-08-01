package com.abhishek.smart_roadtripplanner.dto;

import java.util.List;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({
        "source",
        "destination",
        "distance",
        "estimatedTravelTime",
        "fuelNeeded",
        "fuelCost",
        "hotelCost",
        "foodCost",
        "totalExpense",
        "remainingBudget",
        "budgetStatus",
        "additionalBudgetRequired",
        "tripDays",
        "vehicleRecommendation",
        "temperature",
        "weather",
        "clothingSuggestions",
        "costSource",
        "tripSummary"
})


public class TripResponseDTO {

    private String source;
    private String destination;

    private double distance;
    private String estimatedTravelTime;

    private double fuelNeeded;
    private double fuelCost;

    private double hotelCost;
    private double foodCost;
    private double totalExpense;

    private double remainingBudget;

    private String budgetStatus;
    private double additionalBudgetRequired;

    private long tripDays;
    private String tripSummary;

    private String vehicleRecommendation;

    private double temperature;
    private String weather;

    private List<String> clothingSuggestions;

    private String costSource;

    public TripResponseDTO() {
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public double getDistance() {
        return distance;
    }

    public void setDistance(double distance) {
        this.distance = distance;
    }
    public String getEstimatedTravelTime() {
        return estimatedTravelTime;
    }

    public void setEstimatedTravelTime(String estimatedTravelTime) {
        this.estimatedTravelTime = estimatedTravelTime;
    }

    public String getTripSummary() {
        return tripSummary;
    }

    public void setTripSummary(String tripSummary) {
        this.tripSummary = tripSummary;
    }

    public double getFuelNeeded() {
        return fuelNeeded;
    }

    public void setFuelNeeded(double fuelNeeded) {
        this.fuelNeeded = fuelNeeded;
    }

    public double getFuelCost() {
        return fuelCost;
    }

    public void setFuelCost(double fuelCost) {
        this.fuelCost = fuelCost;
    }

    public double getHotelCost() {
        return hotelCost;
    }

    public void setHotelCost(double hotelCost) {
        this.hotelCost = hotelCost;
    }

    public double getFoodCost() {
        return foodCost;
    }

    public void setFoodCost(double foodCost) {
        this.foodCost = foodCost;
    }

    public double getTotalExpense() {
        return totalExpense;
    }

    public void setTotalExpense(double totalExpense) {
        this.totalExpense = totalExpense;
    }

    public double getRemainingBudget() {
        return remainingBudget;
    }

    public void setRemainingBudget(double remainingBudget) {
        this.remainingBudget = remainingBudget;
    }

    public String getBudgetStatus() {
        return budgetStatus;
    }

    public void setBudgetStatus(String budgetStatus) {
        this.budgetStatus = budgetStatus;
    }

    public double getAdditionalBudgetRequired() {
        return additionalBudgetRequired;
    }

    public void setAdditionalBudgetRequired(double additionalBudgetRequired) {
        this.additionalBudgetRequired = additionalBudgetRequired;
    }

    public long getTripDays() {
        return tripDays;
    }

    public void setTripDays(long tripDays) {
        this.tripDays = tripDays;
    }

    public String getVehicleRecommendation() {
        return vehicleRecommendation;
    }

    public void setVehicleRecommendation(String vehicleRecommendation) {
        this.vehicleRecommendation = vehicleRecommendation;
    }

    public double getTemperature() {
        return temperature;
    }

    public void setTemperature(double temperature) {
        this.temperature = temperature;
    }

    public String getWeather() {
        return weather;
    }

    public void setWeather(String weather) {
        this.weather = weather;
    }

    public List<String> getClothingSuggestions() {
        return clothingSuggestions;
    }

    public void setClothingSuggestions(List<String> clothingSuggestions) {
        this.clothingSuggestions = clothingSuggestions;
    }

    public String getCostSource() {
        return costSource;
    }

    public void setCostSource(String costSource) {
        this.costSource = costSource;
    }
}