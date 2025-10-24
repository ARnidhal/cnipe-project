package com.cnipe.salles.service.impl;
import com.cnipe.salles.entity.Branch;
import com.cnipe.salles.repository.BranchRepository;
import com.cnipe.salles.service.interfaces.BranchService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BranchServiceImpl implements BranchService {
    private final BranchRepository branchRepository;


    @Override
    public Branch createBranch(Branch branch) {
        return branchRepository.save(branch);
    }

    @Override
    public Branch updateBranch(String id, Branch branch) {
        return branchRepository.findById(id)
                .map(existing -> {
                    existing.setName(branch.getName());
                    existing.setLocation(branch.getLocation());
                    return branchRepository.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("Branch not found"));
    }

    @Override
    public void deleteBranch(String id) {
        branchRepository.deleteById(id);

    }

    @Override
    public List<Branch> getAllBranches() {
        return branchRepository.findAll();
    }

    @Override
    public Optional<Branch> getBranchById(String id) {
        return branchRepository.findById(id);
    }
}

