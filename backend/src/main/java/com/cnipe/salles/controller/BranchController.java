package com.cnipe.salles.controller;

import com.cnipe.salles.entity.Branch;
import com.cnipe.salles.entity.Role;
import com.cnipe.salles.entity.Salle;
import com.cnipe.salles.entity.User;
import com.cnipe.salles.repository.SalleRepository;
import com.cnipe.salles.repository.UserRepository;
import com.cnipe.salles.service.interfaces.BranchService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
@CrossOrigin(origins = {
        "https://cnipe-frontend.azurewebsites.net",
        "http://localhost:4200"
})
@RestController
@RequestMapping("/api/branches")
@RequiredArgsConstructor
public class BranchController {
    private final BranchService branchService;
    private final UserRepository userRepository;
    private final SalleRepository salleRepository;

    @PostMapping
    public Branch createBranch(@RequestBody Branch branch) {
        return branchService.createBranch(branch);
    }

    @PutMapping("/{id}")
    public Branch updateBranch(@PathVariable String id, @RequestBody Branch branch) {
        return branchService.updateBranch(id, branch);
    }

    @DeleteMapping("/{id}")
    public void deleteBranch(@PathVariable String id) {
        branchService.deleteBranch(id);
    }

    @GetMapping
    public List<Branch> getAllBranches() {
        return branchService.getAllBranches();
    }

    @GetMapping("/{id}")
    public Optional<Branch> getBranchById(@PathVariable String id) {
        return branchService.getBranchById(id);
    }

    @GetMapping("/{id}/details")
    public ResponseEntity<?> getBranchDetails(@PathVariable String id) {
        Branch branch = branchService.getBranchById(id)
                .orElseThrow(() -> new RuntimeException("Branch not found"));

        // 🔹 Pour l’admin, pas besoin de filtrer les users
        List<User> users = userRepository.findByBranchId(branch.getId());

        // Salles associées
        List<Salle> rooms = salleRepository.findByBranchId(branch.getId());

        Map<String, Object> response = new HashMap<>();
        response.put("branch", branch);
        response.put("users", users); // renvoie tous les utilisateurs de la branche
        response.put("rooms", rooms);

        return ResponseEntity.ok(response);
    }


}

