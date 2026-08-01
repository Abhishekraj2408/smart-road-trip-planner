package com.abhishek.smart_roadtripplanner.service;

import com.abhishek.smart_roadtripplanner.dto.Coordinate;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class CoordinateService {

    private final RestTemplate restTemplate;

    public CoordinateService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public Coordinate getCoordinates(String city) {

        try {

            String url =
                    "https://nominatim.openstreetmap.org/search?q="
                            + city.replace(" ", "%20")
                            + "&format=json&limit=1";

            String response = restTemplate.getForObject(url, String.class);

            ObjectMapper mapper = new ObjectMapper();

            JsonNode root = mapper.readTree(response);

            if(root.isArray() && root.size() > 0){

                double latitude =
                        root.get(0).get("lat").asDouble();

                double longitude =
                        root.get(0).get("lon").asDouble();

                return new Coordinate(latitude, longitude);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        throw new RuntimeException("City not found : " + city);

    }
}
