
package com.driveconnect.service;

import org.springframework.stereotype.Service;

import com.driveconnect.entity.User;
import com.driveconnect.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User registerUser(User user) {
        return userRepository.save(user);
    }

    public User loginUser(String email, String password) {

        return userRepository.findByEmailAndPassword(email, password)
                .orElseThrow(() ->
                    new RuntimeException("Invalid email or password")
                );
    }
}
