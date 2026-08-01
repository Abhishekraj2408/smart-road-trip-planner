package com.abhishek.smart_roadtripplanner.dto;

import java.util.List;

public class WeatherResponseDTO {

    private double temperature;
    private String weather;
    private List<String> clothingSuggestions;

    public WeatherResponseDTO() {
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
}