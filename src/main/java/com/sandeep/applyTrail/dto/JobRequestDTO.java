package com.sandeep.applyTrail.dto;
import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public class JobRequestDTO {
@NotBlank(message = "Company name is required")
private String companyName;

@NotBlank(message = "Role is required")
private String role;

@NotNull(message = "Salary is required")
@PositiveOrZero(message = "Salary cannot be negative")
private BigDecimal salary;

@NotBlank(message = "Status is required")
private String status;

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public void setSalary(BigDecimal salary) {
        this.salary = salary;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getRole() {
        return role;
    }

    public BigDecimal getSalary() {
        return salary;
    }

    public String getStatus() {
        return status;
    }


}
