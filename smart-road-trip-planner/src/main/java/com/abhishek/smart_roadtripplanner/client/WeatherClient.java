package com.abhishek.smart_roadtripplanner.client;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class WeatherClient {

    private final RestTemplate restTemplate;

    public WeatherClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public JsonNode getCurrentWeather(double latitude, double longitude) {

        try {

            String url =
                    "https://api.open-meteo.com/v1/forecast?latitude="
                            + latitude
                            + "&longitude="
                            + longitude
                            + "&current=temperature_2m,weather_code";

            String response = restTemplate.getForObject(url, String.class);

            ObjectMapper mapper = new ObjectMapper();

            return mapper.readTree(response);

        } catch (Exception e) {
            throw new RuntimeException("Unable to fetch weather", e);
        }

    }

}
