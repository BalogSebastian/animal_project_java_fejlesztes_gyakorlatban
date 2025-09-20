package com.allatkert.fejlesztes_alatt.repository;

import com.allatkert.fejlesztes_alatt.model.Animal;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

// AnimalRepository - allatok adatbazis muveletek
@Repository
public interface AnimalRepository extends MongoRepository<Animal, String> {

    // Faj alapjan kereses
    List<Animal> findBySpecies(String species);

    // Veszelyeztetett allatok
    List<Animal> findByEndangeredTrue();

    // Elohely alapjan kereses
    List<Animal> findByHabitat(String habitat);

    // Kor alapjan kereses
    List<Animal> findByAgeGreaterThan(Integer age);
}