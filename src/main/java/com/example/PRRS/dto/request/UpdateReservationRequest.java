package com.example.PRRS.dto.request;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class UpdateReservationRequest {
	private Long id;
	private LocalDateTime startTime;
	private LocalDateTime endTime;
	private Long room_id;
	private Long student_id;
}