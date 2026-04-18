
package com.pension.pension_management.entity;

import jakarta.persistence.*;
        import lombok.Data;
import java.time.LocalDate;

@Entity
@Table(name = "members")
@Data
public class Member {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String memberNumber;   // e.g. PEN-001

    private String firstName;
    private String lastName;
    private LocalDate dateOfBirth;
    private String email;
    private String phone;
    private String address;
    private LocalDate joinDate = LocalDate.now();
    private String status = "ACTIVE";
}