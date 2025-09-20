package com.allatkert.fejlesztes_alatt.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

// Species entitas - allatfajok kezelese
@Document(collection = "species")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Species {

    @Id
    private String id;

    @Field("name")
    private String name;  // faj neve (pl. Oroszlan, Elefant)

    @Field("category")
    private String category;  // kategoria (pl. Ragadozo, Novenyyevo)

    @Field("conservation_status")
    private String conservationStatus;  // vedekezesi allapot

    @Field("average_lifespan")
    private Integer averageLifespan;  // atlagos elettartam
}