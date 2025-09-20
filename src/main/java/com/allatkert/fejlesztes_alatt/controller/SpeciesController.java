package com.allatkert.fejlesztes_alatt.controller;

import com.allatkert.fejlesztes_alatt.model.Species;
import com.allatkert.fejlesztes_alatt.service.SpeciesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

// SpeciesController - fajok REST API vegpontok
@RestController
@RequestMapping("/api/species")
@CrossOrigin(origins = "*")
public class SpeciesController {

    @Autowired
    private SpeciesService speciesService;

    // Osszes faj lekerese - GET /api/species
    @GetMapping
    public ResponseEntity<List<Species>> getAllSpecies() {
        List<Species> species = speciesService.getAllSpecies();
        return ResponseEntity.ok(species);
    }

    // Egy faj lekerese ID alapjan - GET /api/species/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Species> getSpeciesById(@PathVariable String id) {
        Optional<Species> species = speciesService.getSpeciesById(id);
        if (species.isPresent()) {
            return ResponseEntity.ok(species.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Uj faj letrehozasa - POST /api/species
    @PostMapping
    public ResponseEntity<Species> createSpecies(@RequestBody Species species) {
        Species savedSpecies = speciesService.saveSpecies(species);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedSpecies);
    }

    // Faj frissitese - PUT /api/species/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Species> updateSpecies(@PathVariable String id, @RequestBody Species species) {
        Species updatedSpecies = speciesService.updateSpecies(id, species);
        if (updatedSpecies != null) {
            return ResponseEntity.ok(updatedSpecies);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Faj torlese - DELETE /api/species/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSpecies(@PathVariable String id) {
        boolean deleted = speciesService.deleteSpecies(id);
        if (deleted) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Kategoria alapjan kereses - GET /api/species/category/{category}
    @GetMapping("/category/{category}")
    public ResponseEntity<List<Species>> getSpeciesByCategory(@PathVariable String category) {
        List<Species> species = speciesService.getSpeciesByCategory(category);
        return ResponseEntity.ok(species);
    }
}