package com.womensafety.controller;

import com.womensafety.entity.SOSAlert;
import com.womensafety.entity.User;
import com.womensafety.repository.SOSAlertRepository;
import com.womensafety.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    @Autowired UserRepository userRepository;
    @Autowired SOSAlertRepository sosAlertRepository;

    @GetMapping("/users")
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @GetMapping("/sos-alerts")
    public List<SOSAlert> getAllAlerts() {
        return sosAlertRepository.findAllByOrderByCreatedAtDesc();
    }

    @DeleteMapping("/users/{id}")
    public String deleteUser(@PathVariable Long id) {
        userRepository.deleteById(id);
        return "User deleted successfully";
    }
}
