package com.webtrak.admin.controller;

import com.webtrak.admin.dto.BulkUploadResult;
import com.webtrak.admin.dto.CreateUserRequestDto;
import com.webtrak.admin.dto.UserResponseDto;
import com.webtrak.admin.service.UserManagementService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
@Tag(name = "User Management", description = "Create users, bulk upload (Admin only)")
public class UserManagementController {

    private final UserManagementService userManagementService;

    @PostMapping
    @Operation(summary = "Create user")
    public ResponseEntity<UserResponseDto> createUser(
            @AuthenticationPrincipal Long userId,
            @RequestHeader("Authorization") String authorization,
            @Valid @RequestBody CreateUserRequestDto request
    ) {
        String token = authorization.startsWith("Bearer ") ? authorization : "Bearer " + authorization;
        return ResponseEntity.status(HttpStatus.CREATED).body(userManagementService.createUser(token, request));
    }

    @PostMapping(value = "/bulk-upload", consumes = "multipart/form-data")
    @Operation(summary = "Bulk upload users via Excel")
    public ResponseEntity<BulkUploadResult> bulkUpload(
            @RequestHeader("Authorization") String authorization,
            @RequestParam("file") MultipartFile file
    ) {
        String token = authorization.startsWith("Bearer ") ? authorization : "Bearer " + authorization;
        return ResponseEntity.ok(userManagementService.bulkUpload(token, file));
    }

    @GetMapping
    @Operation(summary = "List all users (from Auth service)")
    public ResponseEntity<List<UserResponseDto>> listUsers(
            @RequestHeader("Authorization") String authorization
    ) {
        String token = authorization.startsWith("Bearer ") ? authorization : "Bearer " + authorization;
        return ResponseEntity.ok(userManagementService.getAllUsers(token));
    }
}
