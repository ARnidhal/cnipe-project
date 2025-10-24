package com.cnipe.salles.service.impl;

import com.cnipe.salles.entity.Role;
import com.cnipe.salles.entity.Salle;
import com.cnipe.salles.entity.User;
import com.cnipe.salles.repository.BranchRepository;
import com.cnipe.salles.repository.SalleRepository;
import com.cnipe.salles.repository.UserRepository;
import com.cnipe.salles.service.EmailService;
import com.cnipe.salles.service.interfaces.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final EmailService emailService;
    private final BranchRepository branchRepository;
    private final  SalleRepository salleRepository;

    @Override
    public User createUser(User user) {
        //  garder le mot de passe en clair pour l'envoyer par mail
        String rawPassword = user.getPassword();

        // crypter avant de sauvegarder
        user.setPassword(passwordEncoder.encode(rawPassword));
// Chercher la branche par ID et stocker son nom
        if (user.getBranchId() != null) {
            branchRepository.findById(user.getBranchId())
                    .ifPresent(branch -> user.setBranchName(branch.getName()));
        }
        User saved = userRepository.save(user);

        //  envoyer mail
        String body = "Bonjour " + user.getUsername() + ",\n\n" +
                "Votre compte a été créé avec succès.\n\n" +
                "Identifiant : " + user.getUsername() + "\n" +
                "Mot de passe : " + rawPassword + "\n\n" +
                "Vous pouvez maintenant vous connecter à l'application.";

        emailService.sendSimpleEmail(user.getEmail(), "Création de votre compte", body);

        return saved;
    }
    @Override
    public User updateUser(String id, User user) {
        return userRepository.findById(id)
                .map(existing -> {
                    existing.setUsername(user.getUsername());
                    existing.setEmail(user.getEmail());
                    existing.setRole(user.getRole());
                    existing.setBranchId(user.getBranchId());
                    if (user.getBranchId() != null) {
                        branchRepository.findById(user.getBranchId())
                                .ifPresent(branch -> existing.setBranchName(branch.getName())); // ✅ remplir
                    }
                    return userRepository.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    @Override
    public void deleteUser(String id) { userRepository.deleteById(id); }

    @Override
    public List<User> getAllUsers() { return userRepository.findAll(); }

    @Override
    public Optional<User> getUserById(String id) { return userRepository.findById(id); }

    @Override
    public Optional<User> getUserByUsername(String username) { return userRepository.findByUsername(username); }

    @Override
    public List<User> getUsersByBranch(String branchId) {
        return userRepository.findByBranchId(branchId);
    }
    @Override
    public Optional<User> login(String usernameOrEmail, String password) {
        Optional<User> opt = userRepository.findByUsername(usernameOrEmail)
                .or(() -> userRepository.findByEmail(usernameOrEmail));

        if (opt.isPresent()) {
            User user = opt.get();
            if (passwordEncoder.matches(password, user.getPassword())) {
                return Optional.of(user);
            }
        }
        return Optional.empty();
    }


    @Override
    public boolean resetPassword(String email) {
        Optional<User> optionalUser = userRepository.findByEmail(email);
        if (optionalUser.isEmpty()) {
            return false;
        }

        User user = optionalUser.get();

        // Génération d’un nouveau mot de passe aléatoire
        String newPassword = generateRandomPassword(10);

        // Cryptage avant de sauvegarder
        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);

        // Envoi du mail
        String body = "Bonjour " + user.getUsername() + ",\n\n" +
                "Votre mot de passe a été réinitialisé.\n" +
                "Nouveau mot de passe : " + newPassword + "\n\n" +
                "Vous pouvez maintenant vous connecter avec ce nouveau mot de passe.";

        emailService.sendSimpleEmail(user.getEmail(), "Réinitialisation de votre mot de passe", body);

        return true;
    }

    // Génération simple de mot de passe aléatoire
    private String generateRandomPassword(int length) {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789@#$!";
        Random rnd = new Random();
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            sb.append(chars.charAt(rnd.nextInt(chars.length())));
        }
        return sb.toString();
    }




    @Override
    public boolean generateResetToken(String email) {
        Optional<User> optionalUser = userRepository.findByEmail(email);
        if (optionalUser.isEmpty()) {
            return false;
        }

        User user = optionalUser.get();
        String token = UUID.randomUUID().toString();

        user.setResetToken(token);
        userRepository.save(user);

        // Envoi du token par email
        String body = "Bonjour " + user.getUsername() + ",\n\n" +
                "Voici votre code de réinitialisation : " + token + "\n\n" +
                "Utilisez-le pour choisir un nouveau mot de passe.";

        emailService.sendSimpleEmail(user.getEmail(), "Code de réinitialisation", body);
        return true;
    }

    @Override
    public boolean resetPasswordWithToken(String token, String newPassword) {
        Optional<User> optionalUser = userRepository.findByResetToken(token);
        if (optionalUser.isEmpty()) {
            return false;
        }

        User user = optionalUser.get();
        user.setPassword(passwordEncoder.encode(newPassword));
        user.setResetToken(null); // supprimer le token après usage
        userRepository.save(user);
        return true;
    }



    @Override
    public List<Salle> getSallesByBranchId(String branchId) {
        return salleRepository.findByBranchId(branchId);
    }



}
