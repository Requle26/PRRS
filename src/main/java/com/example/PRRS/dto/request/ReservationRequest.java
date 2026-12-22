package com.example.PRRS.dto.request;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class ReservationRequest {
	private LocalDateTime startTime;
	private LocalDateTime endTime;
	private Long room_id;
	private Long student_id;
}
