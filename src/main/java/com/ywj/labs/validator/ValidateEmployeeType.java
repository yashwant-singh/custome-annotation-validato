package com.ywj.labs.validator;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Constraint(validatedBy = EmployeeTypeValidator.class)
public @interface ValidateEmployeeType {
    String message() default "Invalid employee type: It should be Permanent or Vendor";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
