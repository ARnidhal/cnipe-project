package com.cnipe.salles.entity;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "salles")
@Getter
@Setter
@Data
public class Salle {
    @Id
    private String id;
    private String name;
    private int capacity;
    private String branchId; // FK vers Branch
}
