package com.cnipe.salles.repository;

import com.cnipe.salles.entity.Role;
import com.cnipe.salles.entity.User;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends MongoRepository<User, String> {
    Optional<User> findByUsername(String username);
    Optional<User> findByEmail(String email);
    Optional<User> findByBranchIdAndRole(String branchId, Role role);
    List<User> findByBranchId(String branchId);
    Optional<User> findByResetToken(String resetToken);

}
