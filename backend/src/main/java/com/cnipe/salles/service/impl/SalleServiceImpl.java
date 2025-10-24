package com.cnipe.salles.service.impl;
import com.cnipe.salles.entity.Salle;
import com.cnipe.salles.repository.SalleRepository;
import com.cnipe.salles.service.interfaces.SalleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class SalleServiceImpl implements SalleService {
    private final SalleRepository salleRepository;

    @Override
    public Salle createSalle(Salle salle) {
        return salleRepository.save(salle);
    }

    @Override
    public Salle updateSalle(String id, Salle salle) {
        return salleRepository.findById(id)
                .map(existing -> {
                    existing.setName(salle.getName());
                    existing.setCapacity(salle.getCapacity());
                    existing.setBranchId(salle.getBranchId());
                    return salleRepository.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("Salle not found"));
    }

    @Override
    public void deleteSalle(String id) {
        salleRepository.deleteById(id);
    }

    @Override
    public List<Salle> getSallesByBranch(String branchId) {
        return salleRepository.findByBranchId(branchId);
    }

    @Override
    public Optional<Salle> getSalleById(String id) {
        return salleRepository.findById(id);
    }

    @Override
    public List<Salle> getAllSalles() {
        return salleRepository.findAll();
    }


}
