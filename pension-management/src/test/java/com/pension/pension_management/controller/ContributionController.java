package com.pension.pension_management.controller;

import com.pension.pension_management.dto.ContributionResponse;
import com.pension.pension_management.entity.Contribution;
import com.pension.pension_management.service.ContributionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contributions")
@RequiredArgsConstructor
public class ContributionController {

    private final ContributionService contributionService;

    @PostMapping
    public ContributionResponse add(@RequestBody Contribution contribution) {
        return contributionService.addContribution(contribution);
    }

    @GetMapping
    public List<ContributionResponse> getAll(@RequestParam(required = false) String memberNumber) {
        if (memberNumber != null) {
            return contributionService.getContributions(memberNumber);
        }
        // For simplicity we return all for now
        return List.of();
    }
}