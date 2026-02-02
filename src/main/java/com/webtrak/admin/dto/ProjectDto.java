package com.webtrak.admin.dto;

import com.webtrak.admin.entity.ProjectType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProjectDto {

    private Long id;
    @NotBlank
    private String code;
    @NotBlank
    private String name;
    @NotNull
    private ProjectType projectType;
    private String description;
    @NotNull
    private Boolean active;
}
