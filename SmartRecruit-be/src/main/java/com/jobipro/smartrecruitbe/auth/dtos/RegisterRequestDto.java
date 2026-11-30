package com.jobipro.smartrecruitbe.auth.dtos;

import com.jobipro.smartrecruitbe.user.UserEnum;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record RegisterRequestDto(
        @NotBlank  String fullName,
        @NotBlank String password,
        @Email @NotBlank String email,
        @NotNull UserEnum userType
        )
{
}
