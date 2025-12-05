package com.emp.leavemanagement.Service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.emp.leavemanagement.Entity.Employee;
import com.emp.leavemanagement.Entity.LeaveEntity;
import com.emp.leavemanagement.Exception.BadRequestException;
import com.emp.leavemanagement.Exception.ResourceNotFoundException;
import com.emp.leavemanagement.Repository.EmployeeRepository;
import com.emp.leavemanagement.Repository.LeaveRepository;
import com.emp.leavemanagement.dto.EmployeeDTO;
import com.emp.leavemanagement.dto.LeaveDTO;
import com.emp.leavemanagement.mapper.EmployeeMapper;
import com.emp.leavemanagement.mapper.LeaveMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class LeaveService implements ILeaveService {

	private final LeaveRepository leaveRepository;
	private final EmployeeService employeeService;
	private final LeaveMapper leaveMapper;
	private final EmployeeMapper employeeMapper;
	private final long maximunLeave = 30;
	private final EmployeeRepository employeeRepository;

	@Override
	public LeaveDTO applyLeave(LeaveDTO leaveDTO) {
		log.info("applyLeave method called with employee id: {}", leaveDTO.getEmployeeId());

		// Fetch persistent Employee entity
		Employee employee = employeeRepository.findById(leaveDTO.getEmployeeId())
				.orElseThrow(() -> new ResourceNotFoundException("Employee not found"));

		// Calculate total leave days
		long totalLeave = calculateTotalLeave(leaveDTO.getStartDate(), leaveDTO.getEndDate());

		// Get approved leaves of this employee
		List<LeaveEntity> leaveList = leaveRepository.getAllApprovedLeaveByEmployeeId(leaveDTO.getEmployeeId());

		// Check yearly maximum leave
		long alreadyUsed = leaveList.stream().mapToLong(LeaveEntity::getTotalLeave).sum();
		if (alreadyUsed + totalLeave > maximunLeave) {
			new BadRequestException("You have used all your yearly leave");
		}

		// Convert DTO → Entity
		LeaveEntity leaveEntity = leaveMapper.toEntity(leaveDTO);
		leaveEntity.setEmployee(employee); // attach managed entity
		leaveEntity.setTotalLeave(totalLeave); // set total leave

		LeaveEntity savedLeave = leaveRepository.save(leaveEntity);
		return leaveMapper.toDTO(savedLeave);
	}

	public Long calculateTotalLeave(LocalDateTime startDate, LocalDateTime endDate) {

		// Validate
		if (endDate.isBefore(startDate)) {
			new BadRequestException("End date cannot be before start date");
		}

		// Convert to LocalDate to avoid time issues
		long days = endDate.toLocalDate().toEpochDay() - startDate.toLocalDate().toEpochDay() + 1;

		return days; // total number of leave days
	}

	@Override

	public LeaveDTO updateLeave(Long id, LeaveDTO leaveDto) {
		log.info("updateLeave called with: {}", leaveDto);

		if (leaveDto.getEmployeeId() == null) {
			new BadRequestException("Invalid input: Leave ID and Employee ID are required");
		}

		LeaveEntity existingLeave = leaveRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Leave record not found"));

		if (!existingLeave.getStatus().equals("PENDING")) {
			new BadRequestException("Only pending leave requests can be updated");
		}

		Employee employee = employeeRepository.findById(leaveDto.getEmployeeId())
				.orElseThrow(() -> new ResourceNotFoundException("Employee not found"));

		long totalLeave = calculateTotalLeave(leaveDto.getStartDate(), leaveDto.getEndDate());

		List<LeaveEntity> leaveList = leaveRepository.getAllApprovedLeaveByEmployeeId(leaveDto.getEmployeeId());

		long used = leaveList.stream().filter(l -> !l.getId().equals(existingLeave.getId()))
				.mapToLong(LeaveEntity::getTotalLeave).sum();

		if (used + totalLeave > maximunLeave) {
			new BadRequestException("Updating this leave would exceed yearly leave limit");
		}

		LeaveEntity updatedEntity = leaveMapper.toEntity(leaveDto);
		updatedEntity.setId(existingLeave.getId());
		updatedEntity.setEmployee(employee);
		updatedEntity.setTotalLeave(totalLeave);

		updatedEntity.setStatus(existingLeave.getStatus());

		LeaveEntity savedLeave = leaveRepository.save(updatedEntity);

		log.info("updateLeave completed for ID: {}", savedLeave.getId());
		return leaveMapper.toDTO(savedLeave);
	}

	@Override

	
	public void deleteById(Long id) {
	    log.info("deleteLeaveById called with id: {}", id);

	    if (id == null) {
	        throw new RuntimeException("Invalid Id");
	    }

	    LeaveEntity leaveEntity = leaveRepository.findById(id)
	            .orElseThrow(() -> new ResourceNotFoundException("Leave Not Found"));

	    Employee employee = leaveEntity.getEmployee();

	    if (employee.getActive() != 'Y') {
	        throw new RuntimeException("Leave cannot be deleted because this employee is inactive");
	    }

	    leaveRepository.delete(leaveEntity);

	    log.info("deleteLeaveById completed for ID {}", id);
	}

	public List<LeaveDTO> getAllPendingLeaves() {
		// TODO Auto-generated method stub
		List<LeaveDTO> leaveDTO;
	
		
		 leaveDTO = leaveRepository.findAllByStatus("PENDING").stream().map(e->leaveMapper.toDTO(e)).toList();
		
		
		return leaveDTO;
		
		
	
	}

	@Override
	public List<EmployeeDTO> getAllEmployeeFromstartDateToendDate(LocalDateTime startDate, LocalDateTime endDate) {
		// TODO Auto-generated method stub
		
		

		List<EmployeeDTO>employeeDTO=leaveRepository.findAllEmployeeByDates(startDate,endDate).stream().map(e->employeeMapper.toDTO(e)).toList();
		return employeeDTO;
	}

	@Override
	public LeaveDTO adminApproveLeave(Long leaveId) {
	    log.info("Admin approving leave ID: {}", leaveId);

	    LeaveEntity leave = leaveRepository.findById(leaveId)
	            .orElseThrow(() -> new ResourceNotFoundException("Leave not found"));

	    if (!leave.getStatus().equals("PENDING")) {
	        throw new BadRequestException("Only PENDING leaves can be approved");
	    }

	    leave.setStatus("APPROVED");
	    LeaveEntity saved = leaveRepository.save(leave);

	    return leaveMapper.toDTO(saved);
	}
	@Override
	public LeaveDTO adminRejectLeave(Long leaveId) {
	    log.info("Admin rejecting leave ID: {}", leaveId);

	    LeaveEntity leave = leaveRepository.findById(leaveId)
	            .orElseThrow(() -> new ResourceNotFoundException("Leave not found"));

	    if (!leave.getStatus().equals("PENDING")) {
	        throw new BadRequestException("Only PENDING leaves can be rejected");
	    }

	    leave.setStatus("REJECTED");
	    LeaveEntity saved = leaveRepository.save(leave);

	    return leaveMapper.toDTO(saved);
	}

	
	
	
}
