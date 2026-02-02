package com.webtrak.admin.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Table(name = "leave_rules", schema = "admin")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LeaveRule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String leaveType;

    @Column(nullable = false, length = 50)
    private String userType;

    @Column(nullable = false)
    private Double daysPerYear;

    @Column(nullable = false)
    private Boolean carryForward;

    private Integer maxCarryForwardDays;

    @Column(nullable = false)
    private Boolean autoApprove;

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
