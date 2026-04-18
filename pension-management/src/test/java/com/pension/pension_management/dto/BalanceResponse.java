package com.pension.pension_management.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class BalanceResponse {
    private String memberNumber;
    private BigDecimal totalContributions;
}
