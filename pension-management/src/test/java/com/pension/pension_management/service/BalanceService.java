package com.pension.pension_management.service;

import com.pension.pension_management.dto.BalanceResponse;
import com.pension.pension_management.entity.Contribution;
import com.pension.pension_management.repository.ContributionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class BalanceService {

    private final ContributionRepository contributionRepository;

    public BalanceResponse getBalance(String memberNumber) {
        BigDecimal total = contributionRepository.findByMemberNumberOrderByContributionDateDesc(memberNumber)
                .stream()
                .map(Contribution::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return new BalanceResponse(memberNumber, total);
    }
}