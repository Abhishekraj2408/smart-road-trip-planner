package com.abhishek.smart_roadtripplanner.service;

import com.abhishek.smart_roadtripplanner.client.OpenRouteServiceClient;
import com.abhishek.smart_roadtripplanner.client.WeatherClient;
import com.abhishek.smart_roadtripplanner.dto.Coordinate;
import com.abhishek.smart_roadtripplanner.dto.WeatherResponseDTO;
import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class WeatherService {

    private final WeatherClient weatherClient;
    private final OpenRouteServiceClient openRouteServiceClient;

    public WeatherService(WeatherClient weatherClient,
                          OpenRouteServiceClient openRouteServiceClient) {

        this.weatherClient = weatherClient;
        this.openRouteServiceClient = openRouteServiceClient;
    }

    public WeatherResponseDTO getWeather(String city) {

        Coordinate coordinate =
                openRouteServiceClient.getCoordinates(city);

        JsonNode weatherJson =
                weatherClient.getCurrentWeather(
                        coordinate.getLatitude(),
                        coordinate.getLongitude()
                );

        JsonNode current = weatherJson.get("current");

        double temperature =
                current.get("temperature_2m").asDouble();

        int weatherCode =
                current.get("weather_code").asInt();

        String weather =
                getWeatherDescription(weatherCode);

        List<String> clothes =
                suggestClothes(temperature);

        WeatherResponseDTO response =
                new WeatherResponseDTO();

        response.setTemperature(temperature);
        response.setWeather(weather);
        response.setClothingSuggestions(clothes);

        return response;
    }

    private String getWeatherDescription(int code) {

        switch (code) {

            case 0:
                return "Clear Sky";

            case 1:
            case 2:
            case 3:
                return "Partly Cloudy";

            case 45:
            case 48:
                return "Fog";

            case 51:
            case 53:
            case 55:
                return "Drizzle";

            case 61:
            case 63:
            case 65:
                return "Rain";

            case 71:
            case 73:
            case 75:
                return "Snow";

            case 95:
                return "Thunderstorm";

            default:
                return "Unknown";
        }
    }

    private List<String> suggestClothes(double temperature) {

        List<String> clothes = new ArrayList<>();

        if (temperature >= 35) {

            clothes.add("Cotton T-Shirt");
            clothes.add("Shorts");
            clothes.add("Cap");
            clothes.add("Sunglasses");
            clothes.add("Water Bottle");

        }
        else if (temperature >= 25) {

            clothes.add("T-Shirt");
            clothes.add("Jeans");
            clothes.add("Cap");

        }
        else if (temperature >= 15) {

            clothes.add("Full Sleeve Shirt");
            clothes.add("Light Jacket");
            clothes.add("Jeans");

        }
        else {

            clothes.add("Winter Jacket");
            clothes.add("Sweater");
            clothes.add("Gloves");
            clothes.add("Woolen Cap");

        }

        return clothes;
    }
}