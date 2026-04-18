package com.pension.pension_management.repository;

import com.pension.pension_management.entity.Contribution;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ContributionRepository extends JpaRepository<Contribution, Long> {
    List<Contribution> findByMemberNumberOrderByContributionDateDesc(String memberNumber);
}