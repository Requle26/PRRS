package com.example.PRRS.dto.response;

import com.example.PRRS.entity.ReservedStudents;

import lombok.Data;

@Data
public class ReservedStudentsResponse {
	private Long id;
	private Long reservation_id;
	private Long student_id;
	
	public ReservedStudentsResponse(ReservedStudents rstudents) {
		this.id = rstudents.getId();
		this.reservation_id = rstudents.getReservation().getId();
		this.student_id = rstudents.getStudents().getId();
	}
}
