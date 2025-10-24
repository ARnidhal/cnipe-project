package com.cnipe.salles.controller;

import com.cnipe.salles.entity.Materiel;
import com.cnipe.salles.service.CloudinaryService;
import com.cnipe.salles.service.interfaces.MaterielService;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

@CrossOrigin(origins = {
        "https://cnipe-frontend.azurewebsites.net",
        "http://localhost:4200"
})
@RestController
@RequestMapping("/api/materiels")
@RequiredArgsConstructor
public class MaterielController {

    private final MaterielService materielService;
    private final CloudinaryService cloudinaryService;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @PostMapping(consumes = {"multipart/form-data"})
    public Materiel createMateriel(
            @RequestPart("materiel") String materielJson,
            @RequestPart(value = "file", required = false) MultipartFile file
    ) throws IOException {
        // Convertir le JSON en objet Materiel
        Materiel materiel = objectMapper.readValue(materielJson, Materiel.class);

        // Upload de l’image vers Cloudinary
        if (file != null && !file.isEmpty()) {
            String imageUrl = cloudinaryService.uploadImage(file);
            materiel.setImageUrl(imageUrl); // ✅ Stocker l’URL
        }

        // Sauvegarde du matériel avec l’URL Cloudinary
        return materielService.createMateriel(materiel);
    }

    @PutMapping(value = "/{id}", consumes = {"multipart/form-data"})
    public Materiel updateMateriel(
            @PathVariable String id,
            @RequestPart("materiel") String materielJson,
            @RequestPart(value = "file", required = false) MultipartFile file
    ) throws IOException {
        Materiel materiel = objectMapper.readValue(materielJson, Materiel.class);

        if (file != null && !file.isEmpty()) {
            String imageUrl = cloudinaryService.uploadImage(file);
            materiel.setImageUrl(imageUrl);
        }

        return materielService.updateMateriel(id, materiel);
    }

    @GetMapping
    public List<Materiel> getAllMateriels() {
        return materielService.getAllMateriels();
    }

    @GetMapping("/{id}")
    public Optional<Materiel> getMaterielById(@PathVariable String id) {
        return materielService.getMaterielById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteMateriel(@PathVariable String id) {
        materielService.deleteMateriel(id);
    }

    @GetMapping("/salle/{salleId}")
    public List<Materiel> getMaterielsBySalle(@PathVariable String salleId) {
        return materielService.getMaterielsBySalle(salleId);
    }
}
