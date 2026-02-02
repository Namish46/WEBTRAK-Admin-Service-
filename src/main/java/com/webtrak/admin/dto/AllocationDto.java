package com.webtrak.admin.dto;

import com.webtrak.admin.entity.AllocationType;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AllocationDto {

    private Long id;
    @NotNull
    private Long userId;
    @NotNull
    private Long projectId;
    @NotNull
    private AllocationType allocationType;
    @NotNull
    private LocalDate startDate;
    private LocalDate endDate;
    private Integer percentage;
}
