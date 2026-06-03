package com.kk.springbootcrudingapp.controller;

import com.kk.springbootcrudingapp.dto.EmployeeRequest;
import com.kk.springbootcrudingapp.dto.EmployeeResponse;
import com.kk.springbootcrudingapp.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService service;

    @PostMapping
    public ResponseEntity<EmployeeResponse>
    create(@Valid @RequestBody EmployeeRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.createEmployee(request));
    }

    @GetMapping("/{id}")
    public EmployeeResponse getById(@PathVariable Long id) {

        return service.getEmployee(id);
    }

    @GetMapping
    public List<EmployeeResponse> getAll() {
        return service.getAllEmployees();
    }

    @PutMapping("/{id}")
    public EmployeeResponse update(@PathVariable Long id, @Valid @RequestBody EmployeeRequest request) {
        return service.updateEmployee(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteEmployee(id);
        return ResponseEntity.noContent().build();
    }
}
