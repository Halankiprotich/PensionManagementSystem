package com.pension.pension_management.service;

import com.pension.pension_management.dto.ContributionResponse;
import com.pension.pension_management.entity.Contribution;
import com.pension.pension_management.repository.ContributionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ContributionService {

    private final ContributionRepository contributionRepository;

    public ContributionResponse addContribution(Contribution contribution) {
        Contribution saved = contributionRepository.save(contribution);
        return convertToResponse(saved);
    }

    public List<ContributionResponse> getContributions(String memberNumber) {
        return contributionRepository.findByMemberNumberOrderByContributionDateDesc(memberNumber)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    private ContributionResponse convertToResponse(Contribution c) {
        ContributionResponse r = new ContributionResponse();
        r.setMemberNumber(c.getMemberNumber());
        r.setContributionDate(c.getContributionDate());
        r.setAmount(c.getAmount());
        r.setContributionType(c.getContributionType());
        return r;
    }
}