package com.webtrak.admin.service;

import com.webtrak.admin.dto.ProjectDto;
import com.webtrak.admin.entity.Project;
import com.webtrak.admin.entity.ProjectType;
import com.webtrak.admin.exception.BadRequestException;
import com.webtrak.admin.repository.ProjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProjectService {

    private final ProjectRepository projectRepository;

    @Transactional
    public ProjectDto create(ProjectDto dto) {
        if (projectRepository.existsByCode(dto.getCode())) {
            throw new BadRequestException("Project code already exists: " + dto.getCode());
        }
        Project p = Project.builder()
                .code(dto.getCode())
                .name(dto.getName())
                .projectType(dto.getProjectType())
                .description(dto.getDescription())
                .active(dto.getActive() != null ? dto.getActive() : true)
                .build();
        p = projectRepository.save(p);
        return toDto(p);
    }

    @Transactional
    public ProjectDto update(Long id, ProjectDto dto) {
        Project p = projectRepository.findById(id).orElseThrow(() -> new BadRequestException("Project not found"));
        if (dto.getName() != null) p.setName(dto.getName());
        if (dto.getProjectType() != null) p.setProjectType(dto.getProjectType());
        if (dto.getDescription() != null) p.setDescription(dto.getDescription());
        if (dto.getActive() != null) p.setActive(dto.getActive());
        p = projectRepository.save(p);
        return toDto(p);
    }

    @Transactional(readOnly = true)
    public ProjectDto getById(Long id) {
        Project p = projectRepository.findById(id).orElseThrow(() -> new BadRequestException("Project not found"));
        return toDto(p);
    }

    @Transactional(readOnly = true)
    public List<ProjectDto> listAll() {
        return projectRepository.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<ProjectDto> listActive() {
        return projectRepository.findByActiveTrue().stream().map(this::toDto).collect(Collectors.toList());
    }

    @Transactional
    public void delete(Long id) {
        if (!projectRepository.existsById(id)) {
            throw new BadRequestException("Project not found");
        }
        projectRepository.deleteById(id);
    }

    private ProjectDto toDto(Project p) {
        return ProjectDto.builder()
                .id(p.getId())
                .code(p.getCode())
                .name(p.getName())
                .projectType(p.getProjectType())
                .description(p.getDescription())
                .active(p.getActive())
                .build();
    }
}
