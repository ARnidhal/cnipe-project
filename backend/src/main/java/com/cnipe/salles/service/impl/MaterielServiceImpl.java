package com.cnipe.salles.service.impl;
import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.cnipe.salles.entity.Materiel;
import com.cnipe.salles.repository.MaterielRepository;
import com.cnipe.salles.service.interfaces.MaterielService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MaterielServiceImpl implements MaterielService {
    private final MaterielRepository materielRepository;
    private final Cloudinary cloudinary;
    @Override
    public Materiel createMateriel(Materiel materiel) {
        return materielRepository.save(materiel);
    }

    @Override
    public Materiel updateMateriel(String id, Materiel materiel) {
        return materielRepository.findById(id)
                .map(existing -> {
                    existing.setName(materiel.getName());
                   existing.setDescription(materiel.getDescription());
                   existing.setEtat(materiel.getEtat());
                   existing.setQuantite(materiel.getQuantite());
                    existing.setSource(materiel.getSource());
                    existing.setSalleId(materiel.getSalleId());

                    // Met à jour l'URL de l'image si elle a été changée

                    // Si l'image URL a été modifiée, on met à jour
                    existing.setImageUrl(materiel.getImageUrl());


                    return materielRepository.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("Materiel not found"));
    }

    @Override
    public void deleteMateriel(String id) {
        materielRepository.deleteById(id);
    }

    @Override
    public List<Materiel> getMaterielsBySalle(String salleId) {
        return materielRepository.findBySalleId(salleId);
    }

    @Override
    public Optional<Materiel> getMaterielById(String id) {
        return materielRepository.findById(id);
    }

    @Override
    public String uploadImage(MultipartFile file) throws Exception {
        Map<String, String> uploadResult = cloudinary.uploader().upload(file.getBytes(), ObjectUtils.emptyMap());
        return uploadResult.get("url");  // Retourner l'URL de l'image
    }


    @Override
    public List<Materiel> getAllMateriels() {
        return materielRepository.findAll();
    }
}

