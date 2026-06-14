package com.womensafety.controller;

import com.womensafety.entity.SOSAlert;
import com.womensafety.entity.User;
import com.womensafety.repository.SOSAlertRepository;
import com.womensafety.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/sos")
public class SOSController {

    @Autowired SOSAlertRepository sosAlertRepository;
    @Autowired UserRepository userRepository;

    @PostMapping("/send")
    public ResponseEntity<?> sendSOS(@RequestBody SOSAlert alertRequest) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        SOSAlert alert = new SOSAlert();
        alert.setUser(user);
        alert.setLatitude(alertRequest.getLatitude());
        alert.setLongitude(alertRequest.getLongitude());
        alert.setEmergencyMessage(alertRequest.getEmergencyMessage());
        alert.setLocationAddress(alertRequest.getLocationAddress());

        sosAlertRepository.save(alert);
        return ResponseEntity.ok("SOS Alert sent successfully!");
    }

    @GetMapping("/my-alerts")
    public List<SOSAlert> getMyAlerts() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return sosAlertRepository.findByUserOrderByCreatedAtDesc(user);
    }
}
