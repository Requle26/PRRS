package com.example.PRRS.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.PRRS.dto.request.ReservedStudentRequest;
import com.example.PRRS.dto.request.UpdateReservedStudentRequest;
import com.example.PRRS.dto.response.ReservedStudentsResponse;
import com.example.PRRS.service.ReservedStudentsService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/participate")
public class ReservedStudentController {
	private final ReservedStudentsService serv;
	
	@GetMapping
	public ResponseEntity<List<ReservedStudentsResponse>> getReservedStudents() {
		return ResponseEntity.ok(serv.getReservedStudents());
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ReservedStudentsResponse> getReservedStudent(@PathVariable(name = "id") Long id) {
		ReservedStudentsResponse result = serv.getReservedStudent(id);
		if(result == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		return ResponseEntity.ok(result);
	}
	
	@PostMapping
	public ResponseEntity<ReservedStudentsResponse> createReservedStudent(@RequestBody ReservedStudentRequest request) {
		ReservedStudentsResponse result = serv.createReservedStudent(request);
		if (result == null) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
		}
		return ResponseEntity.status(HttpStatus.CREATED).body(result);
	}
	
	@PutMapping
	public ResponseEntity<ReservedStudentsResponse> updateResevedStudent(@RequestBody UpdateReservedStudentRequest request) {
		ReservedStudentsResponse result = serv.updateReservedStudent(request);
		if(result == null) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
		}
		return ResponseEntity.ok(result);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Boolean> deleteReservedStudent(@PathVariable(name = "id") Long id) {
		boolean result = serv.deleteReservedStuden(id);
		if(!result) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		return ResponseEntity.ok(result);
	}
}
