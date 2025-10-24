package com.cnipe.salles.repository;

import com.cnipe.salles.entity.Branch;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface BranchRepository extends MongoRepository<Branch, String> {}
