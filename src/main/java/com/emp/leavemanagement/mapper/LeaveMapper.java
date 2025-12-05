package com.emp.leavemanagement.mapper;

import org.springframework.stereotype.Component;

import com.emp.leavemanagement.Entity.LeaveEntity;
import com.emp.leavemanagement.dto.LeaveDTO;

@Component
public class LeaveMapper {
	
	public  LeaveDTO toDTO(LeaveEntity entity) {

        LeaveDTO dto = new LeaveDTO();
        dto.setStartDate(entity.getStartDate());
        dto.setEndDate(entity.getEndDate());
        dto.setReason(entity.getReason());
        dto.setYear(entity.getYear());

        // Extract employeeId
        if (entity.getEmployee() != null) {
            dto.setEmployeeId(entity.getEmployee().getId());
        }

        return dto;
    }
	
	public static LeaveEntity toEntity(LeaveDTO dto) {

        LeaveEntity entity = new LeaveEntity();
        entity.setStartDate(dto.getStartDate());
        entity.setEndDate(dto.getEndDate());
        entity.setReason(dto.getReason());
        entity.setYear(dto.getYear());
        
        // status default = "PENDING" (already in entity)
       
        return entity;
    }

}
