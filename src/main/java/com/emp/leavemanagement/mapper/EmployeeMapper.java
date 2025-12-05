package com.emp.leavemanagement.mapper;

import org.springframework.stereotype.Component;

import com.emp.leavemanagement.Entity.Employee;
import com.emp.leavemanagement.dto.EmployeeDTO;

import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class EmployeeMapper {
	
	
	public Employee toEntity(EmployeeDTO employeeDTO) {
		log.info("DTO to Entity convert method got called");
		Employee emp = new Employee();
		emp.setFirstname(employeeDTO.getFirstname());
		emp.setLastname(employeeDTO.getLastname());
		emp.setPassword(employeeDTO.getPassword());
		emp.setEmail(employeeDTO.getEmail());
		emp.setDepartment(employeeDTO.getDepartment());
		emp.setDesignation(employeeDTO.getDesignation());
		
		log.info("DTO to Entity convert method got completed");
		return emp;
	}
	
	public EmployeeDTO toDTO(Employee emp) {
	    EmployeeDTO dto = new EmployeeDTO();
	    dto.setFirstname(emp.getFirstname());
	    dto.setLastname(emp.getLastname());
	    dto.setPassword(emp.getPassword());
	    dto.setEmail(emp.getEmail());
	    dto.setDepartment(emp.getDepartment());
	    dto.setDesignation(emp.getDesignation());
	   
	    return dto;
	}


}
