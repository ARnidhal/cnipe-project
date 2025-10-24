package com.cnipe.salles.service.interfaces;

import com.cnipe.salles.entity.Salle;
import com.cnipe.salles.entity.User;

import java.util.List;
import java.util.Optional;

public interface UserService {


    User createUser(User user);
    User updateUser(String id, User user);
    void deleteUser(String id);
    List<User> getAllUsers();
    Optional<User> getUserById(String id);
    Optional<User> getUserByUsername(String username);
    List<User> getUsersByBranch(String branchId);
    Optional<User> login(String usernameOrEmail, String password);
    boolean resetPassword(String email);
    boolean generateResetToken(String email);
    boolean resetPasswordWithToken(String token, String newPassword);
    List<Salle> getSallesByBranchId(String branchId);

}

