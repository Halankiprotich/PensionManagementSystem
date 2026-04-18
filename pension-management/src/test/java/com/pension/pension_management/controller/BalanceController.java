package com.pension.pension_management.controller;

import com.pension.pension_management.dto.BalanceResponse;
import com.pension.pension_management.service.BalanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/members")
@RequiredArgsConstructor
public class BalanceController {

    private final BalanceService balanceService;

    @GetMapping("/{memberNumber}/balance")
    public BalanceResponse getBalance(@PathVariable String memberNumber) {
        return balanceService.getBalance(memberNumber);
    }
}
