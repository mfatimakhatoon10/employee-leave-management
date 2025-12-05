package com.emp.leavemanagement.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.emp.leavemanagement.Entity.Employee;
import com.emp.leavemanagement.Entity.LeaveEntity;

public interface LeaveRepository extends JpaRepository<LeaveEntity, Long> {
	
	 @Query("SELECT l FROM LeaveEntity l WHERE l.employee.id = :employeeId")
	  List<LeaveEntity> getAllLeaveByEmployeeId(@Param("employeeId") Long employeeId);
	 
	 @Query("SELECT l FROM LeaveEntity l WHERE l.employee.id = :employeeId AND l.status = 'APPROVED'")
	 List<LeaveEntity> getAllApprovedLeaveByEmployeeId(@Param("employeeId") Long employeeId);
	 
	 List<LeaveEntity> findAllByStatus(String status);

	// Logic: (StartA <= EndB) and (EndA >= StartB)
	 @Query("SELECT l.employee FROM LeaveEntity l WHERE l.startDate <= :endDate AND l.endDate >= :startDate")
	 List<Employee> findAllEmployeeByDates(LocalDateTime startDate, LocalDateTime endDate);


	// Optional<Employee> findByStatus(String string);


}
