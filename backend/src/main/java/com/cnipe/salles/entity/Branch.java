package com.cnipe.salles.entity;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "branches")
@Getter
@Setter
@Data
public class Branch {
    @Id
    private String id;
    private String name;
    private String location;
}


