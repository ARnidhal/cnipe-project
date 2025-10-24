package com.cnipe.salles.controller;

import com.cnipe.salles.entity.Salle;
import com.cnipe.salles.entity.User;
import com.cnipe.salles.security.JwtService;
import com.cnipe.salles.service.interfaces.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;
@CrossOrigin(origins = {
        "https://cnipe-frontend.azurewebsites.net",
        "http://localhost:4200"
})
@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;
    private final JwtService jwtService;

    @PostMapping
    public User createUser(@RequestBody User user) {
        return userService.createUser(user);
    }

    @PutMapping("/{id}")
    public User updateUser(@PathVariable String id, @RequestBody User user) {
        return userService.updateUser(id, user);
    }

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable String id) {
        userService.deleteUser(id);
    }

    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/{id}")
    public Optional<User> getUserById(@PathVariable String id) {
        return userService.getUserById(id);
    }

    @GetMapping("/branch/{branchId}")
    public ResponseEntity<List<User>> getUsersByBranch(@PathVariable String branchId) {
        List<User> users = userService.getUsersByBranch(branchId);
        if (users.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(users);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> body) {
        String usernameOrEmail = body.get("usernameOrEmail");
        String password = body.get("password");

        Optional<User> opt = userService.login(usernameOrEmail, password);

        if (opt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Email ou mot de passe incorrect");
        }

        User user = opt.get();
        user.setPassword(null); // ne jamais renvoyer le mot de passe

        String token = jwtService.generateToken(user.getId(), user.getRole().name());

        return ResponseEntity.ok(Map.of(
                "user", user,
                "token", token
        ));
    }

    @PostMapping("/forgot-password")
    public ResponseEntity<Map<String, String>> forgotPassword(@RequestBody Map<String, String> body) {
        String email = body.get("email");
        boolean success = userService.generateResetToken(email);

        if (!success) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("message", "Aucun utilisateur trouvé avec cet email"));
        }

        return ResponseEntity.ok(Map.of("message", "Un code de réinitialisation a été envoyé à votre adresse email."));
    }


    @PostMapping("/reset-password")
    public ResponseEntity<String> resetPassword(@RequestBody Map<String, String> body) {
        String token = body.get("token");
        String newPassword = body.get("newPassword");

        boolean success = userService.resetPasswordWithToken(token, newPassword);

        if (!success) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Token invalide ou expiré");
        }

        return ResponseEntity.ok("Mot de passe modifié avec succès !");
    }



    @GetMapping("/{userId}/salles")
    public ResponseEntity<?> getSallesByUserBranch(@PathVariable String userId) {
        try {
            // Récupérer l'utilisateur
            User user = userService.getUserById(userId)
                    .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));

            // Si l'utilisateur n'a pas de branchId (ex: ADMIN)
            if (user.getBranchId() == null) {
                return ResponseEntity.status(HttpStatus.NO_CONTENT)
                        .body("Cet utilisateur n'est associé à aucune branche.");
            }

            // Récupérer les salles de cette branche
            List<Salle> salles = userService.getSallesByBranchId(user.getBranchId());
            return ResponseEntity.ok(salles);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erreur lors de la récupération des salles : " + e.getMessage());
        }
    }




}
