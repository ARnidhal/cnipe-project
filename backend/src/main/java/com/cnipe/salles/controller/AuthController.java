package com.cnipe.salles.controller;

import com.cnipe.salles.entity.User;
import com.cnipe.salles.repository.UserRepository;
import com.cnipe.salles.security.JwtService;
import com.cnipe.salles.service.interfaces.UserService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@AllArgsConstructor
@CrossOrigin(origins = {
        "https://cnipe-frontend.azurewebsites.net",
        "http://localhost:4200"
})
public class AuthController {












     private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
   @PostMapping("/login")
    public User login(@RequestBody LoginRequest loginRequest) {
        Optional<User> userOpt = userRepository.findByEmail(loginRequest.getEmail());
        if (userOpt.isEmpty()) {
            throw new RuntimeException("Email ou mot de passe incorrect");
        }

        User user = userOpt.get();

        // Vérifier mot de passe
        if (!passwordEncoder.matches(loginRequest.getPassword(), user.getPassword())) {
            throw new RuntimeException("Email ou mot de passe incorrect");
        }

        // Tout est ok
        return user;
    }

    // DTO pour la requête login
    public static class LoginRequest {
        private String email;
        private String password;
        // getters et setters
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
    }
}
