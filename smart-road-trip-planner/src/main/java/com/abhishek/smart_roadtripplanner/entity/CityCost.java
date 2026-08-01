package com.abhishek.smart_roadtripplanner.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "city_cost")
public class CityCost {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String city;

    private double hotelCostPerNight;

    private double foodCostPerPerson;

    public CityCost() {
    }

    public CityCost(String city,
                    double hotelCostPerNight,
                    double foodCostPerPerson) {

        this.city = city;
        this.hotelCostPerNight = hotelCostPerNight;
        this.foodCostPerPerson = foodCostPerPerson;
    }

    public Long getId() {
        return id;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public double getHotelCostPerNight() {
        return hotelCostPerNight;
    }

    public void setHotelCostPerNight(double hotelCostPerNight) {
        this.hotelCostPerNight = hotelCostPerNight;
    }

    public double getFoodCostPerPerson() {
        return foodCostPerPerson;
    }

    public void setFoodCostPerPerson(double foodCostPerPerson) {
        this.foodCostPerPerson = foodCostPerPerson;
    }
}

//test added line


