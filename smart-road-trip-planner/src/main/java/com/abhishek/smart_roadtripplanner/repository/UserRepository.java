package com.abhishek.smart_roadtripplanner.repository;

import com.abhishek.smart_roadtripplanner.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

}
