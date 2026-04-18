package com.pension.pension_management.dto;

import jakarta.persistence.Table;
import lombok.Data;
import java.time.LocalDate;

@Data
public class MemberResponse {
    private String memberNumber;
    private String firstName;
    private String lastName;
    private String email;
    private LocalDate joinDate;
}