package com.abhishek.smart_roadtripplanner.client;

import com.abhishek.smart_roadtripplanner.dto.Coordinate;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class OpenRouteServiceClient {

    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Value("${ors.api.key}")
    private String apiKey;

    public OpenRouteServiceClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public double getDistance(String source, String destination) {

        try {

            Coordinate sourceCoordinate = getCoordinates(source);
            Coordinate destinationCoordinate = getCoordinates(destination);

            String url = "https://api.openrouteservice.org/v2/directions/driving-car";

            HttpHeaders headers = new HttpHeaders();
            headers.set("Authorization", apiKey);
            headers.setContentType(MediaType.APPLICATION_JSON);

            String body = "{ \"coordinates\": [["
                    + sourceCoordinate.getLongitude() + ","
                    + sourceCoordinate.getLatitude() + "],["
                    + destinationCoordinate.getLongitude() + ","
                    + destinationCoordinate.getLatitude() + "]]}";

            HttpEntity<String> entity = new HttpEntity<>(body, headers);

            ResponseEntity<String> response = restTemplate.exchange(
                    url,
                    HttpMethod.POST,
                    entity,
                    String.class
            );

            JsonNode root = objectMapper.readTree(response.getBody());

            double distanceMeters =
                    root.path("routes")
                            .get(0)
                            .path("summary")
                            .path("distance")
                            .asDouble();

            return distanceMeters / 1000.0;

        } catch (Exception e) {
            throw new RuntimeException("Unable to calculate distance: " + e.getMessage());
        }
    }

    public Coordinate getCoordinates(String city) {

        try {

            String url =
                    "https://api.openrouteservice.org/geocode/search?api_key="
                            + apiKey
                            + "&text="
                            + city
                            + ", India"
                            + "&size=1";

            String response =
                    restTemplate.getForObject(url, String.class);

            ObjectMapper mapper = new ObjectMapper();

            JsonNode root = mapper.readTree(response);

            JsonNode features = root.path("features");

            if (features.isEmpty()) {
                throw new RuntimeException("City not found: " + city);
            }

            JsonNode coordinates =
                    features.get(0)
                            .path("geometry")
                            .path("coordinates");

            double longitude = coordinates.get(0).asDouble();

            double latitude = coordinates.get(1).asDouble();

            System.out.println(city + " -> " + latitude + "," + longitude);

            return new Coordinate(latitude, longitude);

        } catch (Exception e) {

            throw new RuntimeException("Unable to fetch coordinates for " + city, e);
        }
    }
}