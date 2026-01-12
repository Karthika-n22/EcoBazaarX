package com.project.ecobazaarx.controller;

import com.project.ecobazaarx.model.CarbonReport;
import com.project.ecobazaarx.model.User;
import com.project.ecobazaarx.service.CarbonReportService;
import com.project.ecobazaarx.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "*")
public class DashboardController {
    
    @Autowired
    private CarbonReportService carbonReportService;
    
    @Autowired
    private UserService userService;
    
    @GetMapping("/carbon-reports/{userId}")
    public ResponseEntity<List<CarbonReport>> getCarbonReports(@PathVariable Long userId) {
        return ResponseEntity.ok(carbonReportService.getReportsByUserId(userId));
    }
    
    @GetMapping("/user/{userId}")
    public ResponseEntity<User> getUserProfile(@PathVariable Long userId) {
        return ResponseEntity.ok(userService.getUserById(userId));
    }
    
    @PutMapping("/user/{userId}")
    public ResponseEntity<User> updateUserProfile(@PathVariable Long userId, @RequestBody User user) {
        return ResponseEntity.ok(userService.updateUser(userId, user));
    }
}
