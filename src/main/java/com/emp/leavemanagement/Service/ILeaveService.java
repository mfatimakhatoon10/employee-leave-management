package com.emp.leavemanagement.Service;

import java.time.LocalDateTime;
import java.util.List;



import com.emp.leavemanagement.dto.EmployeeDTO;
import com.emp.leavemanagement.dto.LeaveDTO;

public interface ILeaveService {

	LeaveDTO applyLeave(LeaveDTO leaveDTO);

	LeaveDTO updateLeave(Long id,LeaveDTO leaveDto);
	
	//void deleteById(Long id,LeaveDTO leaveDto);
	List<LeaveDTO>getAllPendingLeaves();
	
	List<EmployeeDTO>getAllEmployeeFromstartDateToendDate(LocalDateTime startDate,LocalDateTime endDate);

	LeaveDTO adminApproveLeave(Long leaveId);

	LeaveDTO adminRejectLeave(Long leaveId);

	void deleteById(Long id);
}
