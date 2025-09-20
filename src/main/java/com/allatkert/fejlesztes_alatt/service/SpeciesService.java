package com.allatkert.fejlesztes_alatt.service;

import com.allatkert.fejlesztes_alatt.model.Species;
import com.allatkert.fejlesztes_alatt.repository.SpeciesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

// SpeciesService - fajok uzleti logika
@Service
public class SpeciesService {

    @Autowired
    private SpeciesRepository speciesRepository;

    // Osszes faj lekerese
    public List<Species> getAllSpecies() {
        return speciesRepository.findAll();
    }

    // Faj lekerese ID alapjan
    public Optional<Species> getSpeciesById(String id) {
        return speciesRepository.findById(id);
    }

    // Uj faj mentese
    public Species saveSpecies(Species species) {
        return speciesRepository.save(species);
    }

    // Faj frissitese
    public Species updateSpecies(String id, Species updatedSpecies) {
        if (speciesRepository.existsById(id)) {
            updatedSpecies.setId(id);
            return speciesRepository.save(updatedSpecies);
        }
        return null;
    }

    // Faj torlese
    public boolean deleteSpecies(String id) {
        if (speciesRepository.existsById(id)) {
            speciesRepository.deleteById(id);
            return true;
        }
        return false;
    }

    // Kategoria alapjan kereses
    public List<Species> getSpeciesByCategory(String category) {
        return speciesRepository.findByCategory(category);
    }

    // Vedekezesi allapot alapjan
    public List<Species> getSpeciesByConservationStatus(String status) {
        return speciesRepository.findByConservationStatus(status);
    }
}