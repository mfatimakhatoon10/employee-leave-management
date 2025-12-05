package com.emp.leavemanagement.Service;
import java.util.List;

import com.emp.leavemanagement.dto.EmployeeDTO;


public interface IEmployeeService {

	EmployeeDTO createEmployee(EmployeeDTO employeeDTO);

	EmployeeDTO updateEmployeeById(Long id, EmployeeDTO employeeDTO);
	
	void deleteEmployeeById(Long id);
	
	EmployeeDTO getEmployeeById(Long id);

    List<EmployeeDTO> getAllActiveEmployee();
    
    List<EmployeeDTO> getEmployeeByName(String name);

    List<EmployeeDTO> getEmployeeByDepartment(String department);

    List<EmployeeDTO> getEmployeeByDesignation(String designation);
}


