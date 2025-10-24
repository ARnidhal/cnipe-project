package com.cnipe.salles.entity;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;


@Document(collection = "materiels")

@Getter
@Setter
@Data
public class Materiel {
    @Id
    private String id;
    private String name;
    private String description;
    private int quantite ;
    private String etat;
    private int num;
    private String source;
    private String imageUrl;
    private String salleId; // FK vers Salle
}

