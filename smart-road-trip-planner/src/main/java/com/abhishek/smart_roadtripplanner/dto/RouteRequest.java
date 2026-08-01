package com.abhishek.smart_roadtripplanner.dto;

public class RouteRequest {

    private String source;
    private String destination;

    public RouteRequest() {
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
}