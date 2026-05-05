package com.choicecircle.controller;

import com.choicecircle.model.LoginRequest;
import com.choicecircle.model.Person;
import com.choicecircle.service.ChoiceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(originPatterns = "*", allowCredentials = "true")
public class ChoiceController {
    
    @Autowired
    private ChoiceService choiceService;
    
    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(@RequestBody LoginRequest loginRequest) {
        Map<String, Object> result = choiceService.makeChoice(
            loginRequest.getUsername(), 
            loginRequest.getPassword()
        );
        return ResponseEntity.ok(result);
    }
    
    @GetMapping("/status")
    public ResponseEntity<Map<String, Object>> getStatus() {
        return ResponseEntity.ok(choiceService.getSystemStatus());
    }
    
    @GetMapping("/persons")
    public ResponseEntity<List<Person>> getPersons() {
        return ResponseEntity.ok(choiceService.getAllPersons());
    }
    
    // RESET ENDPOINT - This was missing
    @PostMapping("/reset")
    public ResponseEntity<String> resetSystem() {
        choiceService.resetSystem();
        return ResponseEntity.ok("System Reset Successful! All 12 people are now available to make choices again.");
    }
}