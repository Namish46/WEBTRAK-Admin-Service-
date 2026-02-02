package com.webtrak.admin.controller;

import com.webtrak.admin.dto.AllocationDto;
import com.webtrak.admin.service.AllocationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/allocations")
@RequiredArgsConstructor
@Tag(name = "Allocations", description = "User-project allocations")
public class AllocationController {

    private final AllocationService allocationService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'HR')")
    @Operation(summary = "Create allocation")
    public ResponseEntity<AllocationDto> create(@Valid @RequestBody AllocationDto dto) {
        return ResponseEntity.ok(allocationService.create(dto));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'HR')")
    @Operation(summary = "Update allocation")
    public ResponseEntity<AllocationDto> update(@PathVariable Long id, @Valid @RequestBody AllocationDto dto) {
        return ResponseEntity.ok(allocationService.update(id, dto));
    }

    @GetMapping("/user/{userId}")
    @Operation(summary = "Get allocations by user ID")
    public ResponseEntity<List<AllocationDto>> byUser(@PathVariable Long userId) {
        return ResponseEntity.ok(allocationService.findByUserId(userId));
    }

    @GetMapping("/user/{userId}/active")
    @Operation(summary = "Get active allocations by user and date")
    public ResponseEntity<List<AllocationDto>> activeByUser(
            @PathVariable Long userId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date
    ) {
        return ResponseEntity.ok(allocationService.findActiveByUserIdAndDate(userId, date));
    }

    @GetMapping("/project/{projectId}")
    @Operation(summary = "Get allocations by project ID")
    public ResponseEntity<List<AllocationDto>> byProject(@PathVariable Long projectId) {
        return ResponseEntity.ok(allocationService.findByProjectId(projectId));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'HR')")
    @Operation(summary = "Delete allocation")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        allocationService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
