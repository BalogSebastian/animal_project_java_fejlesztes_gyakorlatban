package com.allatkert.fejlesztes_alatt.config;

import com.allatkert.fejlesztes_alatt.model.Animal;
import com.allatkert.fejlesztes_alatt.model.Species;
import com.allatkert.fejlesztes_alatt.service.AnimalService;
import com.allatkert.fejlesztes_alatt.service.SpeciesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;

// DataLoader - kezdo adatok betoltese az alkalmazas inditasakor
@Component
public class DataLoader {

    @Autowired
    private AnimalService animalService;

    @Autowired
    private SpeciesService speciesService;

    @PostConstruct
    public void loadData() {
        // Csak akkor toltunk adatokat, ha ures az adatbazis
        if (speciesService.getAllSpecies().isEmpty()) {
            loadSpecies();
            loadAnimals();
            System.out.println("Kezdo adatok betoltve!");
        }
    }

    private void loadSpecies() {
        // 10 allatfaj letrehozasa
        Species[] species = {
                new Species(null, "Oroszlan", "Ragadozo", "Veszelyeztetett", 12),
                new Species(null, "Elefant", "Novenyyevo", "Veszelyeztetett", 60),
                new Species(null, "Zebra", "Novenyyevo", "Stabil", 25),
                new Species(null, "Zsiraf", "Novenyyevo", "Veszelyeztetett", 20),
                new Species(null, "Gepard", "Ragadozo", "Veszelyeztetett", 10),
                new Species(null, "Farkas", "Ragadozo", "Stabil", 13),
                new Species(null, "Medve", "Mindeno", "Stabil", 25),
                new Species(null, "Delfin", "Ragadozo", "Stabil", 45),
                new Species(null, "Pingvin", "Ragadozo", "Stabil", 20),
                new Species(null, "Koala", "Novenyyevo", "Veszelyeztetett", 15)
        };

        for (Species spec : species) {
            speciesService.saveSpecies(spec);
        }
    }

    private void loadAnimals() {
        // 20 allat letrehozasa
        Animal[] animals = {
                new Animal(null, "Simba", "Oroszlan", 5, 180.0, "Szavanna", true),
                new Animal(null, "Dumbo", "Elefant", 15, 4500.0, "Szavanna", true),
                new Animal(null, "Marty", "Zebra", 7, 350.0, "Szavanna", false),
                new Animal(null, "Melman", "Zsiraf", 10, 1200.0, "Szavanna", true),
                new Animal(null, "King", "Gepard", 4, 65.0, "Szavanna", true),
                new Animal(null, "Balto", "Farkas", 6, 45.0, "Erdo", false),
                new Animal(null, "Baloo", "Medve", 12, 250.0, "Erdo", false),
                new Animal(null, "Flipper", "Delfin", 8, 150.0, "Ocean", false),
                new Animal(null, "Pingu", "Pingvin", 3, 25.0, "Antarktisz", false),
                new Animal(null, "Kenny", "Koala", 5, 12.0, "Ausztralia", true),
                new Animal(null, "Nala", "Oroszlan", 4, 130.0, "Szavanna", true),
                new Animal(null, "Ella", "Elefant", 20, 3800.0, "Szavanna", true),
                new Animal(null, "Stripe", "Zebra", 6, 320.0, "Szavanna", false),
                new Animal(null, "Tall", "Zsiraf", 8, 980.0, "Szavanna", false),
                new Animal(null, "Flash", "Gepard", 3, 55.0, "Szavanna", true),
                new Animal(null, "Alpha", "Farkas", 7, 50.0, "Erdo", false),
                new Animal(null, "Bruno", "Medve", 15, 300.0, "Erdo", false),
                new Animal(null, "Echo", "Delfin", 12, 180.0, "Ocean", false),
                new Animal(null, "Waddle", "Pingvin", 2, 20.0, "Antarktisz", false),
                new Animal(null, "Fuzzy", "Koala", 4, 10.0, "Ausztralia", true)
        };

        for (Animal animal : animals) {
            animalService.saveAnimal(animal);
        }
    }
}