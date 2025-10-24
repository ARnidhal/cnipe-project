package com.cnipe.salles.repository;

import com.cnipe.salles.entity.Materiel;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MaterielRepository extends MongoRepository<Materiel, String> {
    List<Materiel> findBySalleId(String salleId);
}
