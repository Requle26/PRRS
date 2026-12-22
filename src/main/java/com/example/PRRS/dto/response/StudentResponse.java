package com.example.PRRS.dto.response;

import com.example.PRRS.entity.Students;

import lombok.Data;

@Data
public class StudentResponse {
	private Long id;
	private String name;
	
	public StudentResponse(Students students) {
		this.id = students.getId();
		this.name = students.getName();
	}
}
