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

import com.example.PRRS.dto.request.PracticeRoomRequest;
import com.example.PRRS.dto.request.UpdatePracticeRoomRequest;
import com.example.PRRS.dto.response.PracticeRoomResponse;
import com.example.PRRS.service.PracticeRoomService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/room")
public class PracticeRoomController {
	private final PracticeRoomService serv;
	
	@GetMapping
	public ResponseEntity<List<PracticeRoomResponse>> getPracticeRooms() {
		return ResponseEntity.ok(serv.getRooms());
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<PracticeRoomResponse> getPracticeRoom(@PathVariable(name = "id") Long id) {
		if(serv.getRoom(id) == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		return ResponseEntity.ok(serv.getRoom(id));
	}
	
	@PostMapping
	public ResponseEntity<PracticeRoomResponse> createRoom(@RequestBody PracticeRoomRequest request) {
		PracticeRoomResponse room = serv.createRoom(request);
		if(room == null) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
		}
		return ResponseEntity.status(HttpStatus.CREATED).body(room);
	}
	
	@PutMapping
	public ResponseEntity<PracticeRoomResponse> updateRoom(@RequestBody UpdatePracticeRoomRequest request) {
		PracticeRoomResponse room = serv.updateRoom(request);
		if (room == null) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
		}
		return ResponseEntity.ok(room);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Boolean> deleteRoom(@PathVariable(name = "id") Long id) {
		Boolean room = serv.deleteRoom(id);
		if(room) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		return ResponseEntity.ok(room);
	}
}
