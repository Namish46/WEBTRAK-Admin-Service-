package com.webtrak.admin.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.time.Year;

@Entity
@Table(name = "leave_balances", schema = "admin")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LeaveBalance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long userId;

    @Column(nullable = false)
    private Year year;

    @Column(nullable = false, length = 20)
    private String leaveType;

    @Column(nullable = false)
    private Double totalAllowed;

    @Column(nullable = false)
    private Double used;

    @Column(nullable = false)
    private Double balance;

    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    private Instant updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = Instant.now();
        updatedAt = Instant.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = Instant.now();
    }
}
