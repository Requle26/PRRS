package com.example.PRRS.dto.request;

import lombok.Data;

@Data
public class UpdateReservedStudentRequest {
	private Long id;
	private Long student_id;
	private Long reservation_id;
}
