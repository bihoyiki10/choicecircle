package com.choicecircle.service;

import com.choicecircle.model.Person;
import com.choicecircle.model.Choice;
import com.choicecircle.repository.PersonRepository;
import com.choicecircle.repository.ChoiceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import jakarta.annotation.PostConstruct;
import java.util.*;

@Service
public class ChoiceService {
    
    @Autowired
    private PersonRepository personRepository;
    
    @Autowired
    private ChoiceRepository choiceRepository;
    
    private List<String> adminMessages = new ArrayList<>();
    
    @PostConstruct
    public void init() {
        initializeSystem();
    }
    
    public void initializeSystem() {
        if (personRepository.count() == 0) {
            String[] names = {"Gilbert", "Roben", "Belyse", "Divine", "Danny", 
                             "Confiance", "Kagame", "Arsene", "Amina", "Cloude", 
                             "Danton", "Byusa"};
            
            for (String name : names) {
                Person person = new Person(name, name);
                person.setAvailable(true);
                person.setHasChosen(false);
                person.setSelectedPerson(null);
                personRepository.save(person);
                System.out.println("Added user: " + name);
            }
            System.out.println("12 persons initialized successfully!");
        }
    }
    
    // RESET METHOD - This resets the entire system
    public void resetSystem() {
        System.out.println("========================================");
        System.out.println("ADMIN: Resetting system...");
        System.out.println("========================================");
        
        // Delete all existing data
        personRepository.deleteAll();
        choiceRepository.deleteAll();
        adminMessages.clear();
        
        // Reinitialize with fresh data
        String[] names = {"Gilbert", "Roben", "Belyse", "Divine", "Danny", 
                         "Confiance", "Kagame", "Arsene", "Amina", "Cloude", 
                         "Danton", "Byusa"};
        
        for (String name : names) {
            Person person = new Person(name, name);
            person.setAvailable(true);
            person.setHasChosen(false);
            person.setSelectedPerson(null);
            personRepository.save(person);
            System.out.println("Reset - Added user: " + name);
        }
        
        adminMessages.add("[" + new Date() + "] System was reset by Admin");
        
        System.out.println("========================================");
        System.out.println("Reset Complete! " + personRepository.count() + " persons available.");
        System.out.println("Available persons: " + personRepository.findByIsAvailableTrue().size());
        System.out.println("========================================");
    }
    
    public Map<String, Object> makeChoice(String username, String password) {
        Map<String, Object> response = new HashMap<>();
        
        Optional<Person> personOpt = personRepository.findByName(username);
        
        if (personOpt.isEmpty()) {
            response.put("success", false);
            response.put("message", "Invalid username: " + username);
            return response;
        }
        
        Person user = personOpt.get();
        
        if (!user.getPassword().equals(password)) {
            response.put("success", false);
            response.put("message", "Invalid password");
            return response;
        }
        
        if (user.isHasChosen()) {
            response.put("success", false);
            response.put("message", "You have already made your choice!");
            return response;
        }
        
        List<Person> availablePersons = personRepository.findByIsAvailableTrue();
        List<Person> others = new ArrayList<>();
        for (Person p : availablePersons) {
            if (!p.getName().equals(username)) {
                others.add(p);
            }
        }
        
        if (others.isEmpty()) {
            response.put("success", false);
            response.put("message", "No one else is available to choose! Please ask admin to reset the system.");
            return response;
        }
        
        Random random = new Random();
        Person selectedPerson = others.get(random.nextInt(others.size()));
        
        Choice choice = new Choice(username, selectedPerson.getName());
        choiceRepository.save(choice);
        
        user.setSelectedPerson(selectedPerson.getName());
        user.setHasChosen(true);
        user.setAvailable(false);
        personRepository.save(user);
        
        selectedPerson.setAvailable(false);
        personRepository.save(selectedPerson);
        
        String message = String.format("[%s] User '%s' selected '%s'", 
            new Date().toString(), username, selectedPerson.getName().toUpperCase());
        adminMessages.add(message);
        
        response.put("success", true);
        response.put("selectedPerson", selectedPerson.getName().toUpperCase());
        response.put("message", "You selected: " + selectedPerson.getName().toUpperCase());
        
        return response;
    }
    
    public List<String> getAdminMessages() {
        return new ArrayList<>(adminMessages);
    }
    
    public Map<String, Object> getSystemStatus() {
        Map<String, Object> status = new HashMap<>();
        long total = personRepository.count();
        long available = personRepository.findByIsAvailableTrue().size();
        long chosen = personRepository.findByHasChosenTrue().size();
        
        status.put("totalPersons", total);
        status.put("remainingPersons", available);
        status.put("chosenPersons", chosen);
        status.put("allChoices", choiceRepository.findAllByOrderByTimestampDesc());
        status.put("adminMessages", adminMessages);
        
        return status;
    }
    
    public List<Person> getAllPersons() {
        return personRepository.findAll();
    }
}