package com.abhishek.smart_roadtripplanner.repository;

import com.abhishek.smart_roadtripplanner.entity.Trip;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TripRepository extends JpaRepository<Trip, Long> {

}

