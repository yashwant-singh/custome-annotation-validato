package com.ywj.labs.dto;

import com.ywj.labs.validator.ValidateEmployeeType;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class Employee {
    @NotBlank(message = "firstName shouldn't be null or empty")
    String firstName;
    @NotBlank(message = "lastName shouldn't be null or empty")
    String lastName;
    @NotNull(message = "department shouldn't be null")
    @NotEmpty(message = "department shouldn't be empty")
    String department;
    @Email(message = "invalid email")
    String email;
    @ValidateEmployeeType
    String jobType;
}
