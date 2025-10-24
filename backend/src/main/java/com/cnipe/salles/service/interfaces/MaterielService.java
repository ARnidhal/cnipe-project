package com.cnipe.salles.service.interfaces;

import com.cnipe.salles.entity.Materiel;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Optional;

public interface MaterielService {
    Materiel createMateriel(Materiel materiel);
    Materiel updateMateriel(String id, Materiel materiel);
    void deleteMateriel(String id);
    List<Materiel> getMaterielsBySalle(String salleId);
    List<Materiel> getAllMateriels();
    Optional<Materiel> getMaterielById(String id);
    public String uploadImage(MultipartFile file) throws Exception;
}

