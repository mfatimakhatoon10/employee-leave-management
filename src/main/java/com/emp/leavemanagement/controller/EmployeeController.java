package com.emp.leavemanagement.controller;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.emp.leavemanagement.Service.EmployeeService;
import com.emp.leavemanagement.dto.EmployeeDTO;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/employees")
@Slf4j
public class EmployeeController {

    private final EmployeeService employeeService;
    
    
    @PostMapping
    public ResponseEntity<EmployeeDTO> createEmployee(@RequestBody EmployeeDTO employeeDTO) {
    	log.info("createEmployee called");
        return ResponseEntity.ok(employeeService.createEmployee(employeeDTO));
    }

    @PutMapping("/updateEmployee/{id}")
    public ResponseEntity<EmployeeDTO> updateEmployee(@PathVariable Long id,
             @RequestBody EmployeeDTO employeeDTO) {
    	log.info("updateEmployee called");
        return ResponseEntity.ok(employeeService.updateEmployeeById(id, employeeDTO));
    }

    @GetMapping("/active")
    public ResponseEntity<List<EmployeeDTO>> getAllActiveEmployee() {
    	log.info("getAllActiveEmployee called");
        return ResponseEntity.ok(employeeService.getAllActiveEmployee());
    }
    
    @DeleteMapping("/deleteEmployee/{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable Long id) {
    	log.info("deleteEmployee called");
        employeeService.deleteEmployeeById(id);
        return ResponseEntity.ok("Employee soft deleted successfully");
    }
    @GetMapping("/{employeeId}")
    public ResponseEntity<EmployeeDTO> getEmployeeById(@PathVariable("employeeId") Long employeeId) {
    	log.info("getAllActiveEmployee called");
        return ResponseEntity.ok(employeeService.getEmployeeById(employeeId));
    }


}

