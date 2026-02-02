package com.webtrak.admin.service;

import com.webtrak.admin.client.AuthServiceClient;
import com.webtrak.admin.dto.BulkUploadResult;
import com.webtrak.admin.dto.CreateUserRequestDto;
import com.webtrak.admin.dto.UserResponseDto;
import com.webtrak.admin.exception.BadRequestException;
import lombok.RequiredArgsConstructor;
import org.apache.poi.ss.usermodel.*;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.util.*;

@Service
@RequiredArgsConstructor
public class UserManagementService {

    private final AuthServiceClient authServiceClient;

    public UserResponseDto createUser(String bearerToken, CreateUserRequestDto request) {
        if (request.getEmail() == null || request.getEmail().isBlank()) {
            throw new BadRequestException("Email is required");
        }
        if (request.getPassword() == null || request.getPassword().length() < 8) {
            throw new BadRequestException("Password must be at least 8 characters");
        }
        if (request.getRoles() == null || request.getRoles().isEmpty()) {
            throw new BadRequestException("At least one role is required");
        }
        try {
            return authServiceClient.createUser(bearerToken, request);
        } catch (Exception e) {
            throw new BadRequestException("Failed to create user: " + e.getMessage());
        }
    }

    public BulkUploadResult bulkUpload(String bearerToken, MultipartFile file) {
        BulkUploadResult result = BulkUploadResult.builder()
                .totalRows(0)
                .successCount(0)
                .failureCount(0)
                .errors(new ArrayList<>())
                .build();
        try (InputStream is = file.getInputStream()) {
            Workbook workbook = WorkbookFactory.create(is);
            Sheet sheet = workbook.getSheetAt(0);
            int rows = 0;
            int success = 0;
            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row == null) continue;
                rows++;
                try {
                    CreateUserRequestDto dto = rowToDto(row);
                    if (dto.getEmail() == null || dto.getEmail().isBlank()) {
                        result.getErrors().add("Row " + (i + 1) + ": Email is required");
                        result.setFailureCount(result.getFailureCount() + 1);
                        continue;
                    }
                    authServiceClient.createUser(bearerToken, dto);
                    success++;
                } catch (Exception e) {
                    result.getErrors().add("Row " + (i + 1) + ": " + e.getMessage());
                    result.setFailureCount(result.getFailureCount() + 1);
                }
            }
            result.setTotalRows(rows);
            result.setSuccessCount(success);
        } catch (Exception e) {
            throw new BadRequestException("Invalid Excel file: " + e.getMessage());
        }
        return result;
    }

    public List<UserResponseDto> getAllUsers(String bearerToken) {
        try {
            return authServiceClient.getAllUsers(bearerToken);
        } catch (Exception e) {
            throw new BadRequestException("Failed to fetch users: " + e.getMessage());
        }
    }

    private String cellStr(Cell cell) {
        if (cell == null) return null;
        return switch (cell.getCellType()) {
            case STRING -> cell.getStringCellValue().trim();
            case NUMERIC -> String.valueOf((long) cell.getNumericCellValue());
            case BOOLEAN -> String.valueOf(cell.getBooleanCellValue());
            default -> null;
        };
    }

    private CreateUserRequestDto rowToDto(Row row) {
        String email = cellStr(row.getCell(0));
        String password = cellStr(row.getCell(1));
        if (password == null || password.length() < 8) password = "Default@123";
        String firstName = cellStr(row.getCell(2));
        String lastName = cellStr(row.getCell(3));
        String employeeId = cellStr(row.getCell(4));
        String userType = cellStr(row.getCell(5));
        if (userType == null) userType = "FULL_TIME";
        String status = cellStr(row.getCell(6));
        if (status == null) status = "ACTIVE";
        String rolesStr = cellStr(row.getCell(7));
        Set<String> roles = new HashSet<>();
        if (rolesStr != null && !rolesStr.isBlank()) {
            for (String r : rolesStr.split("[,;]")) {
                String t = r.trim().toUpperCase();
                if (!t.isEmpty()) roles.add(t);
            }
        }
        if (roles.isEmpty()) roles.add("EMPLOYEE");

        return CreateUserRequestDto.builder()
                .email(email)
                .password(password)
                .firstName(firstName)
                .lastName(lastName)
                .employeeId(employeeId)
                .userType(userType)
                .status(status)
                .roles(roles)
                .build();
    }
}
