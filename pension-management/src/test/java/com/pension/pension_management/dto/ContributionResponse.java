package com.pension.pension_management.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class ContributionResponse {
    private String memberNumber;
    private LocalDate contributionDate;
    private BigDecimal amount;
    private String contributionType;
}
