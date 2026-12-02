package com.jobipro.smartrecruitbe.auth.dtos;

import com.jobipro.smartrecruitbe.shared.validations.ValidBCryptPassword;
import jakarta.validation.constraints.NotBlank;

public record LoginRequestDto(
        @NotBlank String email,
        @NotBlank @ValidBCryptPassword String password
) {
}
