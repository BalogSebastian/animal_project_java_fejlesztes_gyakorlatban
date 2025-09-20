package com.allatkert.fejlesztes_alatt.controller;

import com.allatkert.fejlesztes_alatt.model.Animal;
import com.allatkert.fejlesztes_alatt.service.AnimalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

// AnimalController - allatok REST API vegpontok
@RestController
@RequestMapping("/api/animals")
@CrossOrigin(origins = "*")
public class AnimalController {

    @Autowired
    private AnimalService animalService;

    // Osszes allat lekerese - GET /api/animals
    @GetMapping
    public ResponseEntity<List<Animal>> getAllAnimals() {
        List<Animal> animals = animalService.getAllAnimals();
        return ResponseEntity.ok(animals);
    }

    // Egy allat lekerese ID alapjan - GET /api/animals/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Animal> getAnimalById(@PathVariable String id) {
        Optional<Animal> animal = animalService.getAnimalById(id);
        if (animal.isPresent()) {
            return ResponseEntity.ok(animal.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Uj allat letrehozasa - POST /api/animals
    @PostMapping
    public ResponseEntity<Animal> createAnimal(@RequestBody Animal animal) {
        Animal savedAnimal = animalService.saveAnimal(animal);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedAnimal);
    }

    // Allat frissitese - PUT /api/animals/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Animal> updateAnimal(@PathVariable String id, @RequestBody Animal animal) {
        Animal updatedAnimal = animalService.updateAnimal(id, animal);
        if (updatedAnimal != null) {
            return ResponseEntity.ok(updatedAnimal);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Allat torlese - DELETE /api/animals/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAnimal(@PathVariable String id) {
        boolean deleted = animalService.deleteAnimal(id);
        if (deleted) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Faj alapjan kereses - GET /api/animals/species/{species}
    @GetMapping("/species/{species}")
    public ResponseEntity<List<Animal>> getAnimalsBySpecies(@PathVariable String species) {
        List<Animal> animals = animalService.getAnimalsBySpecies(species);
        return ResponseEntity.ok(animals);
    }

    // Veszelyeztetett allatok - GET /api/animals/endangered
    @GetMapping("/endangered")
    public ResponseEntity<List<Animal>> getEndangeredAnimals() {
        List<Animal> animals = animalService.getEndangeredAnimals();
        return ResponseEntity.ok(animals);
    }
}