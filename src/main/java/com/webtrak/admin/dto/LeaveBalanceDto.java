package com.webtrak.admin.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Year;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LeaveBalanceDto {

    private Long id;
    @NotNull
    private Long userId;
    @NotNull
    private Year year;
    @NotNull
    private String leaveType;
    @NotNull
    private Double totalAllowed;
    private Double used;
    private Double balance;
}
