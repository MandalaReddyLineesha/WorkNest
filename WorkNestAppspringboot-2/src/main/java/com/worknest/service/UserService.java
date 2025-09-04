package com.worknest.service;



import com.worknest.model.User;
import com.worknest.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepository;
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User save(User user) { return userRepository.save(user); }
    public Optional<User> findByUsername(String username) { return userRepository.findByUsername(username); }
    public List<User> getAllUsers() { return userRepository.findAll(); }
}


