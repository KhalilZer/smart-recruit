package com.jobipro.smartrecruitbe.shared.validations;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.nio.charset.StandardCharsets;

public class BCryptPasswordValidator implements ConstraintValidator<ValidBCryptPassword,String> {

    @Override
    public boolean isValid(String password, ConstraintValidatorContext context) {
        if(password.isEmpty()) return true;
        return password.getBytes(StandardCharsets.UTF_8).length<=72;
    }
}
