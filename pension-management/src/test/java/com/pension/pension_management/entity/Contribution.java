package com.pension.pension_management.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "contributions")
@Data
public class Contribution {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String memberNumber;

    private LocalDate contributionDate = LocalDate.now();
    private BigDecimal amount;
    private String contributionType = "MONTHLY";
    private String description;
}