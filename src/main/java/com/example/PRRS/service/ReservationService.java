package com.example.PRRS.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.PRRS.dto.request.ReservationRequest;
import com.example.PRRS.dto.request.UpdateReservationRequest;
import com.example.PRRS.dto.response.ReservationResponse;
import com.example.PRRS.entity.PracticeRoom;
import com.example.PRRS.entity.Reservation;
import com.example.PRRS.entity.Students;
import com.example.PRRS.repository.PracticeRoomRepository;
import com.example.PRRS.repository.ReservationRepository;
import com.example.PRRS.repository.StudentsRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class ReservationService {
	private final ReservationRepository rsvRepo;
	private final PracticeRoomRepository prmRepo;
	private final StudentsRepository stdRepo;
	
	public List<ReservationResponse> getReservations() {
		return rsvRepo.findAll().stream().map(ReservationResponse::new).toList();
	}
	
	public ReservationResponse getReservation(Long id) {
		Reservation reservation = rsvRepo.findById(id).orElse(null);
		if (reservation == null) {
			return null;
		}
		return new ReservationResponse(reservation);
	}
	
	public ReservationResponse createReservation(ReservationRequest request) {
		if (request.getStartTime() == null || request.getEndTime() == null 
				|| request.getRoom_id() == null || request.getStudent_id() == null) {
			return null;
		}
		PracticeRoom room = prmRepo.findById(request.getRoom_id()).orElse(null);
		Students student = stdRepo.findById(request.getStudent_id()).orElse(null);
		
		if (room == null || student == null) {
			return null;
		}
		
		if (request.getEndTime().isBefore(request.getStartTime())) {
			return null;
		}
		
		if (rsvRepo.search(request.getStartTime(), request.getEndTime(), request.getRoom_id()).size() != 0) {
			return null;
		}
		
		Reservation reservation = Reservation.builder()
				.startTime(request.getStartTime())
				.endTime(request.getEndTime())
				.practiceRoom(room)
				.students(student)
				.build();
		Reservation result = rsvRepo.save(reservation);
		return new ReservationResponse(result);
	}
	
	public ReservationResponse updateReservation(UpdateReservationRequest request) {
		Reservation reservation = rsvRepo.findById(request.getId()).orElse(null);
		if (reservation == null) {
			return null;
		}
	
		Students student = stdRepo.findById(request.getStudent_id()).orElse(null);
		PracticeRoom room = prmRepo.findById(request.getStudent_id()).orElse(null);
		
		if (student == null || room == null) {
			return null;
		}
		
		if (request.getEndTime().isBefore(request.getStartTime())) {
			return null;
		}
		
		reservation.setStartTime(request.getStartTime());
		reservation.setEndTime(request.getEndTime());
		reservation.setStudents(student);
		reservation.setPracticeRoom(room);
		
		return new ReservationResponse(reservation);
	}
	
	public boolean deleteReservation(Long id) {
		Reservation reserve = rsvRepo.findById(id).orElse(null);
		if(reserve == null) {
			return false;
		}
		rsvRepo.deleteById(id);
		return true;
	}
}