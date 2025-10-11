package com.eventcraft.service;

import com.eventcraft.model.User;
import com.eventcraft.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public User createUser(User user) {
        return userRepository.save(user);
    }

    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    public Optional<User> getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User updateUser(User user) {
        return userRepository.save(user);
    }

    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    public boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }

    public User reportUser(Long userId) {
        Optional<User> userOpt = userRepository.findById(userId);
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            user.setReports(user.getReports() + 1);
            return userRepository.save(user);
        }
        return null;
    }

    public User promoteUser(Long userId) {
        Optional<User> userOpt = userRepository.findById(userId);
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            user.setStars(user.getStars() + 1);
            return userRepository.save(user);
        }
        return null;
    }
}

<<<<<<< HEAD
<<<<<<< HEAD





=======
>>>>>>> parent of b7e6217 (add apiGateway and configServer)
=======
>>>>>>> parent of b7e6217 (add apiGateway and configServer)
