package com.allatkert.fejlesztes_alatt.service;

import com.allatkert.fejlesztes_alatt.model.Animal;
import com.allatkert.fejlesztes_alatt.repository.AnimalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

// AnimalService - allatok uzleti logika
@Service
public class AnimalService {

    @Autowired
    private AnimalRepository animalRepository;

    // Osszes allat lekerese
    public List<Animal> getAllAnimals() {
        return animalRepository.findAll();
    }

    // Allat lekerese ID alapjan
    public Optional<Animal> getAnimalById(String id) {
        return animalRepository.findById(id);
    }

    // Uj allat mentese
    public Animal saveAnimal(Animal animal) {
        return animalRepository.save(animal);
    }

    // Allat frissitese
    public Animal updateAnimal(String id, Animal updatedAnimal) {
        if (animalRepository.existsById(id)) {
            updatedAnimal.setId(id);
            return animalRepository.save(updatedAnimal);
        }
        return null;
    }

    // Allat torlese
    public boolean deleteAnimal(String id) {
        if (animalRepository.existsById(id)) {
            animalRepository.deleteById(id);
            return true;
        }
        return false;
    }

    // Faj alapjan kereses
    public List<Animal> getAnimalsBySpecies(String species) {
        return animalRepository.findBySpecies(species);
    }

    // Veszelyeztetett allatok
    public List<Animal> getEndangeredAnimals() {
        return animalRepository.findByEndangeredTrue();
    }

    // Elohely alapjan kereses
    public List<Animal> getAnimalsByHabitat(String habitat) {
        return animalRepository.findByHabitat(habitat);
    }
}