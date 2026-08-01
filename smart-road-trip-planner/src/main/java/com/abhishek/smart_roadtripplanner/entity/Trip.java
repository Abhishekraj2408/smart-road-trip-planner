package com.abhishek.smart_roadtripplanner.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "trips")
public class Trip {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private String source;

        private String destination;

        private double distance;

        private double mileage;

        private double fuelPrice;

        private double budget;

        private int travelers;

        private String vehicleType;

        private LocalDate startDate;

        private LocalDate endDate;

        public Trip() {
        }

        public Trip(String source, String destination,
                    double distance,
                    double mileage,
                    double fuelPrice,
                    double budget,
                    int travelers,
                    String vehicleType,
                    LocalDate startDate,
                    LocalDate endDate) {

            this.source = source;
            this.destination = destination;
            this.distance = distance;
            this.mileage = mileage;
            this.fuelPrice = fuelPrice;
            this.budget = budget;
            this.travelers = travelers;
            this.vehicleType = vehicleType;
            this.startDate = startDate;
            this.endDate = endDate;
        }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public double getMileage() {
        return mileage;
    }

    public void setMileage(double mileage) {
        this.mileage = mileage;
    }

    public double getFuelPrice() {
        return fuelPrice;
    }

    public void setFuelPrice(double fuelPrice) {
        this.fuelPrice = fuelPrice;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public int getTravelers() {
        return travelers;
    }

    public void setTravelers(int travelers) {
        this.travelers = travelers;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }
    // Generate Getters and Setters
    }

