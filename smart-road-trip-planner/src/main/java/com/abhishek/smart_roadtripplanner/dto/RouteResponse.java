package com.abhishek.smart_roadtripplanner.dto;

public class RouteResponse {

    private double distance;
    private double duration;

    public RouteResponse() {
    }

    public RouteResponse(double distance, double duration) {
        this.distance = distance;
        this.duration = duration;
    }

    public double getDistance() {
        return distance;
    }

    public void setDistance(double distance) {
        this.distance = distance;
    }

    public double getDuration() {
        return duration;
    }

    public void setDuration(double duration) {
        this.duration = duration;
    }
}
