package com.abhishek.smart_roadtripplanner.service;
import com.abhishek.smart_roadtripplanner.entity.User;
import com.abhishek.smart_roadtripplanner.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    public User registerUser(User user) {
        return userRepository.save(user);
    }
}
