package com.webtrak.admin.controller;

import com.webtrak.admin.dto.LeaveBalanceDto;
import com.webtrak.admin.service.LeaveBalanceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.Year;
import java.util.List;

@RestController
@RequestMapping("/api/leave-balances")
@RequiredArgsConstructor
@Tag(name = "Leave Balances", description = "Award/manage leave balances (HR/Admin)")
public class LeaveBalanceController {

    private final LeaveBalanceService leaveBalanceService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'HR')")
    @Operation(summary = "Create or update leave balance (e.g. award leaves to interns)")
    public ResponseEntity<LeaveBalanceDto> createOrUpdate(@Valid @RequestBody LeaveBalanceDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(leaveBalanceService.createOrUpdate(dto));
    }

    @GetMapping("/user/{userId}")
    @Operation(summary = "Get leave balances by user ID")
    public ResponseEntity<List<LeaveBalanceDto>> byUser(@PathVariable Long userId) {
        return ResponseEntity.ok(leaveBalanceService.findByUserId(userId));
    }

    @GetMapping("/user/{userId}/year/{year}")
    @Operation(summary = "Get leave balances by user and year")
    public ResponseEntity<List<LeaveBalanceDto>> byUserAndYear(@PathVariable Long userId, @PathVariable Year year) {
        return ResponseEntity.ok(leaveBalanceService.findByUserIdAndYear(userId, year));
    }
}
