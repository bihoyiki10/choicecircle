package com.choicecircle.model;

import jakarta.persistence.*;

@Entity
@Table(name = "persons")
public class Person {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(unique = true, nullable = false)
    private String name;
    
    @Column(nullable = false)
    private String password;
    
    @Column(nullable = false)
    private boolean isAvailable;
    
    @Column(nullable = false)
    private boolean hasChosen;
    
    private String selectedPerson;
    
    private String selectedTime;
    
    // Default constructor
    public Person() {}
    
    // Constructor with name and password
    public Person(String name, String password) {
        this.name = name;
        this.password = password;
        this.isAvailable = true;
        this.hasChosen = false;
        this.selectedPerson = null;
        this.selectedTime = null;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
    
    public boolean isAvailable() {
        return isAvailable;
    }
    
    public void setAvailable(boolean available) {
        isAvailable = available;
    }
    
    public boolean isHasChosen() {
        return hasChosen;
    }
    
    public void setHasChosen(boolean hasChosen) {
        this.hasChosen = hasChosen;
    }
    
    public String getSelectedPerson() {
        return selectedPerson;
    }
    
    public void setSelectedPerson(String selectedPerson) {
        this.selectedPerson = selectedPerson;
    }
    
    public String getSelectedTime() {
        return selectedTime;
    }
    
    public void setSelectedTime(String selectedTime) {
        this.selectedTime = selectedTime;
    }
}