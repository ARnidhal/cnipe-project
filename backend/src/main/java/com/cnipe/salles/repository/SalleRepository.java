package com.cnipe.salles.repository;

import com.cnipe.salles.entity.Salle;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface SalleRepository extends MongoRepository<Salle, String> {
    List<Salle> findByBranchId(String branchId);

}
