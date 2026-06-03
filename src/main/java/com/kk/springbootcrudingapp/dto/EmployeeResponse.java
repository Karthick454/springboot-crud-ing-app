package com.kk.springbootcrudingapp.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class EmployeeResponse {
    private Long id;
    private String name;
    private String email;
    private String department;
    private Double salary;
}