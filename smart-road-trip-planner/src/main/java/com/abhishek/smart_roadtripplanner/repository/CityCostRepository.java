package com.abhishek.smart_roadtripplanner.repository;

import com.abhishek.smart_roadtripplanner.entity.CityCost;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CityCostRepository extends JpaRepository<CityCost, Long> {

    CityCost findByCityIgnoreCase(String city);

}