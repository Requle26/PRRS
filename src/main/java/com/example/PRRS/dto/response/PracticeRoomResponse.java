package com.example.PRRS.dto.response;

import java.util.List;

import com.example.PRRS.entity.PracticeRoom;

import lombok.Data;

@Data
public class PracticeRoomResponse {
	private Long id;
	private String name;
	private List<ReservationResponse> reservation;
	
	public PracticeRoomResponse(PracticeRoom room) {
		this.id = room.getId();
		this.name = room.getName();
		if(room.getReservation() != null) {
			this.reservation = room.getReservation().stream().map(ReservationResponse::new).toList();
		}
	}
}
