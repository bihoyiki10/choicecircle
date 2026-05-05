package com.choicecircle.repository;

import com.choicecircle.model.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.List;

@Repository
public interface PersonRepository extends JpaRepository<Person, Long> {
    Optional<Person> findByName(String name);
    List<Person> findByIsAvailableTrue();
    List<Person> findByHasChosenTrue();
    List<Person> findByHasChosenFalse();
}