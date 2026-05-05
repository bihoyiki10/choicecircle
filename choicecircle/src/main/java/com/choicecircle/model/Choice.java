package com.choicecircle.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "choices")
public class Choice {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String chooser;
    
    @Column(nullable = false)
    private String chosen;
    
    @Column(nullable = false)
    private LocalDateTime timestamp;
    
    // Default constructor
    public Choice() {}
    
    // Constructor with chooser and chosen
    public Choice(String chooser, String chosen) {
        this.chooser = chooser;
        this.chosen = chosen;
        this.timestamp = LocalDateTime.now();
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getChooser() {
        return chooser;
    }
    
    public void setChooser(String chooser) {
        this.chooser = chooser;
    }
    
    public String getChosen() {
        return chosen;
    }
    
    public void setChosen(String chosen) {
        this.chosen = chosen;
    }
    
    public LocalDateTime getTimestamp() {
        return timestamp;
    }
    
    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}