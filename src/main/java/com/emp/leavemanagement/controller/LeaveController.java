package com.emp.leavemanagement.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

//import com.emp.leavemanagement.Entity.Employee;
import com.emp.leavemanagement.Service.ILeaveService;
import com.emp.leavemanagement.dto.EmployeeDTO;
import com.emp.leavemanagement.dto.LeaveDTO;
import com.emp.leavemanagement.dto.StartEndingDateDTO;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/leaves")
@Slf4j
public class LeaveController {
	
	private final ILeaveService leaveService;
	
	@PostMapping
	public ResponseEntity<LeaveDTO> applyLeave(@RequestBody LeaveDTO leaveDTO) {
		log.info("applyLeave called");
		return ResponseEntity.ok(leaveService.applyLeave(leaveDTO));
	}

	@PutMapping("/{id}")
	public ResponseEntity<LeaveDTO> updateLeaveById(@PathVariable Long id, @RequestBody LeaveDTO leaveDTO) {
		log.info("updateLeaveById is called");
		return ResponseEntity.ok(leaveService.updateLeave(id, leaveDTO));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteById(@PathVariable Long id) {
		leaveService.deleteById(id);
		return ResponseEntity.ok("Employee soft deleted successfully");
	}

	@GetMapping("/pending_leaves")
	public ResponseEntity<List<LeaveDTO>> allPendingLeave() {
		return ResponseEntity.ok(leaveService.getAllPendingLeaves());

	}

	@PostMapping("/employeeByLeaves")
	public ResponseEntity<List<EmployeeDTO>> allEmployeeByDates(@RequestBody StartEndingDateDTO startEndingDateDTO) {
		log.info("allEmployeeByDates");
		return ResponseEntity.ok(leaveService.getAllEmployeeFromstartDateToendDate(startEndingDateDTO.getStartDate(),
				startEndingDateDTO.getEndDate()));

	}
	@GetMapping("/approvedleave{leaveId}")
    public ResponseEntity<LeaveDTO> getLeaveById(@PathVariable("leaveId") Long leaveId) {
    	log.info("approvedleave called");
        return ResponseEntity.ok(leaveService.adminApproveLeave(leaveId));
    }
	
	@GetMapping("/rejectleave{leaveId}")
    public ResponseEntity<LeaveDTO> getById(@PathVariable("leaveId") Long leaveId) {
    	log.info("rejectleave called");
        return ResponseEntity.ok(leaveService.adminRejectLeave(leaveId));
    }
	
	
}



