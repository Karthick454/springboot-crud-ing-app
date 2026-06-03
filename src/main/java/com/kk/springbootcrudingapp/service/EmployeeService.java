package com.kk.springbootcrudingapp.service;

import com.kk.springbootcrudingapp.dto.EmployeeRequest;
import com.kk.springbootcrudingapp.dto.EmployeeResponse;

import java.util.List;

public interface EmployeeService {

    EmployeeResponse createEmployee(EmployeeRequest request);
    EmployeeResponse getEmployee(Long id);
    List<EmployeeResponse> getAllEmployees();
    EmployeeResponse updateEmployee(Long id, EmployeeRequest request);
    void deleteEmployee(Long id);
}