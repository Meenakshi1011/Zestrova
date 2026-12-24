package com.zestrova.user.dto;

import com.zestrova.user.entity.UserRole;
import com.zestrova.user.entity.UserStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.UUID;

@Getter
@AllArgsConstructor
public class UserResponse {

    private UUID userId;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String profileImageUrl;
    private UserRole role;
    private UserStatus status;
}