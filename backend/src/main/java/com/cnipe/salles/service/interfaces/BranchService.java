package com.cnipe.salles.service.interfaces;

import com.cnipe.salles.entity.Branch;

import java.util.List;
import java.util.Optional;

public interface BranchService {
    Branch createBranch(Branch branch);
    Branch updateBranch(String id, Branch branch);
    void deleteBranch(String id);
    List<Branch> getAllBranches();
    Optional<Branch> getBranchById(String id);
}

