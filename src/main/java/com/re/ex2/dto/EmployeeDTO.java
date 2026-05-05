package com.re.ex2.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

public class EmployeeDTO {
    @Min(value = 18)
    @Max(value = 60)
    private int age;
}
