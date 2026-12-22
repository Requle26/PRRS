package com.example.PRRS.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.PRRS.dto.request.PracticeRoomRequest;
import com.example.PRRS.dto.request.UpdatePracticeRoomRequest;
import com.example.PRRS.dto.response.PracticeRoomResponse;
import com.example.PRRS.entity.PracticeRoom;
import com.example.PRRS.repository.PracticeRoomRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class PracticeRoomService {
	private final PracticeRoomRepository prmRepo;
	
	public List<PracticeRoomResponse> getRooms() {
		return prmRepo.findAll().stream().map(PracticeRoomResponse::new).toList();
	}
	
	public PracticeRoomResponse getRoom(Long id) {
		PracticeRoom room = prmRepo.findById(id).orElse(null);
		if(room == null) {
			return null;
		}
		return new PracticeRoomResponse(room);
	}
	
	public PracticeRoomResponse createRoom(PracticeRoomRequest request) {
		if(request.getName() == null) {
			return null;
		}
		PracticeRoom room = PracticeRoom.builder()
				.name(request.getName())
				.build();
		PracticeRoom result = prmRepo.save(room);
		return new PracticeRoomResponse(result);
	}
	
	public PracticeRoomResponse updateRoom(UpdatePracticeRoomRequest request) {
		PracticeRoom room = prmRepo.findById(request.getId()).orElse(null);
		if (room == null) {
			return null;
		}
		return new PracticeRoomResponse(room);
	}
	
	public boolean deleteRoom(Long id) {
		PracticeRoom room = prmRepo.findById(id).orElse(null);
		if (room == null) {
			return false;
		}
		prmRepo.deleteById(id);
		return true;
	}
}
