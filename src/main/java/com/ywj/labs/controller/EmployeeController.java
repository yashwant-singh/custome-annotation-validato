package com.ywj.labs.controller;

import com.ywj.labs.dto.Employee;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeController {

    @PostMapping("/save")
    public Employee saveEmployee(@RequestBody @Valid Employee employee) {
        return employee;
    }
}
