package com.emp.leavemanagement.Service;

import java.util.List;
import org.springframework.stereotype.Service;

import com.emp.leavemanagement.Entity.Employee;
import com.emp.leavemanagement.Exception.BadRequestException;
import com.emp.leavemanagement.Exception.ResourceNotFoundException;
import com.emp.leavemanagement.Repository.EmployeeRepository;
import com.emp.leavemanagement.dto.EmployeeDTO;
import com.emp.leavemanagement.mapper.EmployeeMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmployeeService implements IEmployeeService {
	
	private final EmployeeMapper employeeMapper;
	private final EmployeeRepository employeeRepository;
	
	@Override
	public EmployeeDTO createEmployee(EmployeeDTO employeeDTO) {
		log.info("createEmployee method got called with FirstName : {}", employeeDTO.getFirstname());
		
		if(employeeDTO.getFirstname()==null || employeeDTO.getFirstname().isBlank())
			 throw new RuntimeException("Invalid Input");
		
		if (employeeDTO.getEmail() == null || !employeeDTO.getEmail().matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
			 throw new RuntimeException("Invalid Input");
		}
      /*  if(!(getEmployeeByEmail(employeeDTO.getEmail())==null)) {
        	 throw new RuntimeException("Invalid Input");
        }*/
		Employee employee = employeeMapper.toEntity(employeeDTO);
		Employee savedEmployee = employeeRepository.save(employee);
		log.info("createEmployee method got completed");
		return employeeMapper.toDTO(savedEmployee);
	}

	@Override
	public EmployeeDTO updateEmployeeById(Long id, EmployeeDTO employeeDTO) {
		 log.info("updateEmployee method got called with ID : {}", id);

		    if (employeeDTO.getFirstname() == null || employeeDTO.getFirstname().isBlank()) {
		    	new ResourceNotFoundException("Invalid Input");
		    }
		   
		    Employee existingEmployee = employeeRepository.findById(id)
		            .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));
		    Employee updatedEmployee = employeeMapper.toEntity(employeeDTO);
		    updatedEmployee.setId(existingEmployee.getId()); 
		    Employee savedEmployee = employeeRepository.save(updatedEmployee);

		    log.info("updateEmployee method got completed for ID : {}", id);
		    return employeeMapper.toDTO(savedEmployee);
	}

	@Override
	public void deleteEmployeeById(Long id) {
		log.info("deleteEmployeeById method got called with id : {}", id);
		
		if(id==null)
			new ResourceNotFoundException("Invalid Id Exception");
		
		Employee employee = employeeRepository.findById(id)
				.orElseThrow(()-> new ResourceNotFoundException("Employee Not Found"));
	    employee.setActive('N');
	    employeeRepository.save(employee);
		log.info("deleteEmployeeById method got completed");
	
		
	}

	@Override
	public List<EmployeeDTO> getAllActiveEmployee() {
		log.info("getAllActiveEmployee method got called");
		List<EmployeeDTO> employeeDTO = employeeRepository.getAllActiveEmployees().stream().map(e->employeeMapper.toDTO(e)).toList();
		return employeeDTO;
	}

	@Override
	public List<EmployeeDTO> getEmployeeByName(String name) {
		log.info("getEmployeeByName method got called with name : {}", name);
		
		if(name==null || name.isBlank())
			throw new RuntimeException("Invalid Id Exception");
		List<EmployeeDTO> employeeDTO = employeeRepository.findByFirstname(name).stream().map(e->employeeMapper.toDTO(e)).toList();
		return employeeDTO;
	}

	@Override
	public List<EmployeeDTO> getEmployeeByDepartment(String department) {
		log.info("getEmployeeByName method got called with department : {}", department);
		if(department==null || department.isBlank())
			new ResourceNotFoundException("Invalid Id Exception");
		List<EmployeeDTO> employeeDTO = employeeRepository.findByDepartment(department).stream().map(e->employeeMapper.toDTO(e)).toList();
		return employeeDTO;
	}

	@Override
	public List<EmployeeDTO> getEmployeeByDesignation(String designation) {
		log.info("getEmployeeByName method got called with designation : {}", designation);
		if(designation==null || designation.isBlank())
			new ResourceNotFoundException("Invalid Id Exception");
		List<EmployeeDTO> employeeDTO = employeeRepository.findByDesignation(designation).stream().map(e->employeeMapper.toDTO(e)).toList();
		return employeeDTO;
	}

	@Override
	public EmployeeDTO getEmployeeById(Long id) {
		log.info("getEmployeeById method got called with id : {}", id);
		if(id==null)
			throw new RuntimeException("Invalid Id Exception");
		Employee employee = employeeRepository.findById(id)
				.orElseThrow(()->new ResourceNotFoundException("Employee Not Found"));
		log.info("getEmployeeById method got completed");
		return employeeMapper.toDTO(employee);
	}
    public EmployeeDTO getEmployeeByEmail(String email) {
    	log.info("getEmployeeByEmail method got called with email:{}",email);
    	Employee employee=employeeRepository.findByEmail(email);
    	return employeeMapper.toDTO(employee);
    }

}
