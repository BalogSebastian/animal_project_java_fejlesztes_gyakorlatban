package com.allatkert.fejlesztes_alatt.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

// Allat entitas - egy allatot reprezental az adatbazisban
@Document(collection = "animals")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Animal {

    @Id
    private String id;

    @Field("name")
    private String name;  // allat neve

    @Field("species")
    private String species;  // faj neve

    @Field("age")
    private Integer age;  // eletkor evekben

    @Field("weight")
    private Double weight;  // suly kg-ban

    @Field("habitat")
    private String habitat;  // elohely

    @Field("endangered")
    private Boolean endangered;  // veszelyeztetett-e
}