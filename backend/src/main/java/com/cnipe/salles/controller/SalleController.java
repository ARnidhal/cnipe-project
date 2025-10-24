package com.cnipe.salles.controller;

import com.cnipe.salles.entity.Branch;
import com.cnipe.salles.entity.Salle;
import com.cnipe.salles.service.interfaces.SalleService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@CrossOrigin(origins = {
        "https://cnipe-frontend.azurewebsites.net",
        "http://localhost:4200"
})
@RestController
@RequestMapping("/api/salles")
@RequiredArgsConstructor
public class SalleController {
    private final SalleService salleService;

    @PostMapping
    public Salle createSalle(@RequestBody Salle salle) {
        return salleService.createSalle(salle);
    }

    @PutMapping("/{id}")
    public Salle updateSalle(@PathVariable String id, @RequestBody Salle salle) {
        return salleService.updateSalle(id, salle);
    }

    @DeleteMapping("/{id}")
    public void deleteSalle(@PathVariable String id) {
        salleService.deleteSalle(id);
    }

    @GetMapping("/branch/{branchId}")
    public List<Salle> getSallesByBranch(@PathVariable String branchId) {
        return salleService.getSallesByBranch(branchId);
    }

    @GetMapping
    public List<Salle> getAllSalles() {
        return salleService.getAllSalles();
    }

    @GetMapping("/{id}")
    public Optional<Salle> getSalleById(@PathVariable String id) {
        return salleService.getSalleById(id);
    }
}

