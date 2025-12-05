package com.emp.leavemanagement.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.emp.leavemanagement.Entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

	//public Employee findById(int id);
    List<Employee> findByActive(String active);

    List<Employee> findByFirstnameContainingAndActive(String firstName, String active);

    List<Employee> findByDepartmentAndActive(String department, String active);

    List<Employee> findByDesignationAndActive(String designation, String active);

    List<Employee>  findByFirstname(String name);
    
    @Query("SELECT e FROM Employee e WHERE e.active = 'Y'")
    List<Employee> getAllActiveEmployees();

	List<Employee> findByDepartment(String department);

	//List<Employee> findByDesignation(String designation);

	List<Employee> findByDesignation(String designation);

	Employee findByEmail(String email);
}