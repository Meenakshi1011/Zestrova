package com.zestrova.admin.dto;

import com.zestrova.user.entity.UserStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateUserStatusRequest {

    @NotNull(message = "User status is required")
    private UserStatus status;
}