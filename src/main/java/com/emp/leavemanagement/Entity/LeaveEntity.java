package com.emp.leavemanagement.Entity;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Entity
@Setter
@Getter
public class LeaveEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;
	private LocalDateTime startDate;
	private LocalDateTime endDate;
	private String status="PENDING";
	private String reason;
	private Long year;
	private Long totalLeave;
	@ManyToOne
	@JsonIgnore 
	private Employee employee;

}
