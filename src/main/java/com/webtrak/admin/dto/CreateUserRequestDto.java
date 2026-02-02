package com.webtrak.admin.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateUserRequestDto {

    private String email;
    private String password;
    private String firstName;
    private String lastName;
    private String employeeId;
    private String userType;
    private String status;
    private Set<String> roles;
}
