package com.cnipe.salles.entity;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "users")

@Getter
@Setter
@Data
public class User {
    @Id
    private String id;
    private String username;
    private String password;
    private String email;
    private Role role; // ADMIN / USER
    private String branchId; // null si Admin
    private String branchName;
    private String resetToken;

}

