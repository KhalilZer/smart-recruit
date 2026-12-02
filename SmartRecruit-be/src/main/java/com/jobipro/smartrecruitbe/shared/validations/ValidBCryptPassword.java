package com.jobipro.smartrecruitbe.shared.validations;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = BCryptPasswordValidator.class)
public @interface ValidBCryptPassword {

    String message() default "Password must not exceed 72 bytes";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

}
