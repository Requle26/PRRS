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

import com.example.PRRS.dto.request.ReservationRequest;
import com.example.PRRS.dto.request.UpdateReservationRequest;
import com.example.PRRS.dto.response.ReservationResponse;
import com.example.PRRS.service.ReservationService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/reservation")
public class ReservationController {
	private final ReservationService rsvServ;
	
	@GetMapping
	public ResponseEntity<List<ReservationResponse>> getReservations() {
		return ResponseEntity.ok(rsvServ.getReservations());
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ReservationResponse> getReservation(@PathVariable(name = "id") Long id) {
		ReservationResponse result = rsvServ.getReservation(id);
		if(result == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		return ResponseEntity.ok(result);
	}
	
	@PostMapping
	public ResponseEntity<ReservationResponse> createReservation(@RequestBody ReservationRequest request) {
		ReservationResponse result = rsvServ.createReservation(request);
		if (result == null) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
		}
		return ResponseEntity.status(HttpStatus.CREATED).body(result);
	}
	
	@PutMapping
	public ResponseEntity<ReservationResponse> updateReservation(@RequestBody UpdateReservationRequest request) {
		ReservationResponse result = rsvServ.updateReservation(request);
		if (result == null) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
		}
		return ResponseEntity.ok(result);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Boolean> deleteReservation(@PathVariable(name = "id") Long id) {
		boolean result = rsvServ.deleteReservation(id);
		if (!result) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		return ResponseEntity.ok(result);
	}
	
}