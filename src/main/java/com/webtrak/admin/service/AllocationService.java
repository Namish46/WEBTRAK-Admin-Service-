package com.webtrak.admin.service;

import com.webtrak.admin.dto.AllocationDto;
import com.webtrak.admin.entity.Allocation;
import com.webtrak.admin.entity.AllocationType;
import com.webtrak.admin.entity.Project;
import com.webtrak.admin.exception.BadRequestException;
import com.webtrak.admin.repository.AllocationRepository;
import com.webtrak.admin.repository.ProjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AllocationService {

    private final AllocationRepository allocationRepository;
    private final ProjectRepository projectRepository;

    @Transactional
    public AllocationDto create(AllocationDto dto) {
        Project project = projectRepository.findById(dto.getProjectId())
                .orElseThrow(() -> new BadRequestException("Project not found"));
        Allocation a = Allocation.builder()
                .userId(dto.getUserId())
                .project(project)
                .allocationType(dto.getAllocationType())
                .startDate(dto.getStartDate())
                .endDate(dto.getEndDate())
                .percentage(dto.getPercentage())
                .build();
        a = allocationRepository.save(a);
        return toDto(a);
    }

    @Transactional
    public AllocationDto update(Long id, AllocationDto dto) {
        Allocation a = allocationRepository.findById(id).orElseThrow(() -> new BadRequestException("Allocation not found"));
        if (dto.getEndDate() != null) a.setEndDate(dto.getEndDate());
        if (dto.getAllocationType() != null) a.setAllocationType(dto.getAllocationType());
        if (dto.getPercentage() != null) a.setPercentage(dto.getPercentage());
        a = allocationRepository.save(a);
        return toDto(a);
    }

    @Transactional(readOnly = true)
    public List<AllocationDto> findByUserId(Long userId) {
        return allocationRepository.findByUserId(userId).stream().map(this::toDto).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<AllocationDto> findByProjectId(Long projectId) {
        return allocationRepository.findByProject_Id(projectId).stream().map(this::toDto).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<AllocationDto> findActiveByUserIdAndDate(Long userId, LocalDate date) {
        return allocationRepository.findActiveByUserIdAndDate(userId, date).stream().map(this::toDto).collect(Collectors.toList());
    }

    @Transactional
    public void delete(Long id) {
        if (!allocationRepository.existsById(id)) {
            throw new BadRequestException("Allocation not found");
        }
        allocationRepository.deleteById(id);
    }

    private AllocationDto toDto(Allocation a) {
        return AllocationDto.builder()
                .id(a.getId())
                .userId(a.getUserId())
                .projectId(a.getProject().getId())
                .allocationType(a.getAllocationType())
                .startDate(a.getStartDate())
                .endDate(a.getEndDate())
                .percentage(a.getPercentage())
                .build();
    }
}
