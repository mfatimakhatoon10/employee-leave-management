package com.emp.leavemanagement.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class LeaveDTO {

	private LocalDateTime startDate;
	private LocalDateTime endDate;
	private String reason;
	private Long year;
	private Long employeeId;
	private Long totalLeave;
}
