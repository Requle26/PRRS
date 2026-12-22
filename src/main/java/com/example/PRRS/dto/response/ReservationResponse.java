package com.example.PRRS.dto.response;

import java.time.LocalDateTime;
import java.util.List;

import com.example.PRRS.entity.Reservation;

import lombok.Data;

@Data
public class ReservationResponse {
	private Long id;
	private LocalDateTime startTime;
	private LocalDateTime endTime;
	private Long room_id;
	private Long student_id;
	private List<ReservedStudentsResponse> rStudents;
	
	public ReservationResponse(Reservation reservation) {
		this.id = reservation.getId();
		this.startTime = reservation.getStartTime();
		this.endTime = reservation.getEndTime();
		this.room_id = reservation.getPracticeRoom().getId();
		if (reservation.getStudents() == null) {
			this.student_id = null;
		} else {
			this.student_id = reservation.getStudents().getId();			
		}
		if (reservation.getRStudents() != null) {
			this.rStudents = reservation.getRStudents().stream().map(ReservedStudentsResponse::new).toList();
		}
	}
}