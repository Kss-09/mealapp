package com.mealapp.backend.security;

import com.mealapp.backend.entity.User;
import com.mealapp.backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public User registerUser(User user){
        user.setCreatedAt(LocalDateTime.now());

        return userRepository.save(user);
    }
}
