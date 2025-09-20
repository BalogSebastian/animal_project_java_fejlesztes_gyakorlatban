package com.allatkert.fejlesztes_alatt.repository;

import com.allatkert.fejlesztes_alatt.model.Species;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

// SpeciesRepository - fajok adatbazis muveletek
@Repository
public interface SpeciesRepository extends MongoRepository<Species, String> {

    // Kategoria alapjan kereses
    List<Species> findByCategory(String category);

    // Vedekezesi allapot alapjan
    List<Species> findByConservationStatus(String status);
}