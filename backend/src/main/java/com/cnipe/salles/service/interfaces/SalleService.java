package com.cnipe.salles.service.interfaces;

import com.cnipe.salles.entity.Branch;
import com.cnipe.salles.entity.Salle;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Optional;

public interface SalleService {
    Salle createSalle(Salle salle);
    Salle updateSalle(String id, Salle salle);
    void deleteSalle(String id);
    List<Salle> getSallesByBranch(String branchId);
    Optional<Salle> getSalleById(String id);
    List<Salle> getAllSalles();

}

