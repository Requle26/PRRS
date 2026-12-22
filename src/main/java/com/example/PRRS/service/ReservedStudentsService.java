package com.example.PRRS.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.PRRS.dto.request.ReservedStudentRequest;
import com.example.PRRS.dto.request.UpdateReservedStudentRequest;
import com.example.PRRS.dto.response.ReservedStudentsResponse;
import com.example.PRRS.entity.Reservation;
import com.example.PRRS.entity.ReservedStudents;
import com.example.PRRS.entity.Students;
import com.example.PRRS.repository.ReservationRepository;
import com.example.PRRS.repository.ReservedStudentsRepository;
import com.example.PRRS.repository.StudentsRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class ReservedStudentsService {
	private final ReservedStudentsRepository rstdRepo;
	private final ReservationRepository rsvRepo;
	private final StudentsRepository stdRepo;
	
	public List<ReservedStudentsResponse> getReservedStudents() {
		return rstdRepo.findAll().stream().map(ReservedStudentsResponse::new).toList();
	}
	
	public ReservedStudentsResponse getReservedStudent(Long id) {
		ReservedStudents result = rstdRepo.findById(id).orElse(null);
		if (result == null) {
			return null;
		}
		return new ReservedStudentsResponse(result);
	}
	
	public ReservedStudentsResponse createReservedStudent(ReservedStudentRequest request) {
		if (request.getReservation_id() == null || request.getStudent_id() == null) {
			return null;
		}
		
		Students student = stdRepo.findById(request.getStudent_id()).orElse(null);
		Reservation reservation = rsvRepo.findById(request.getReservation_id()).orElse(null);
		
		if (student == null || reservation == null) {
			return null;
		}
		
		ReservedStudents rstudent = ReservedStudents.builder()
				.students(student)
				.reservation(reservation)
				.build();
		ReservedStudents result = rstdRepo.save(rstudent);
		return new 	ReservedStudentsResponse(result);
	}
	
	public ReservedStudentsResponse updateReservedStudent(UpdateReservedStudentRequest request) {
		ReservedStudents rStudent = rstdRepo.findById(request.getId()).orElse(null);
		if (rStudent == null) {
			return null;
		}
		
		
		Reservation reservation = rsvRepo.findById(request.getReservation_id()).orElse(null);
		Students student = stdRepo.findById(request.getStudent_id()).orElse(null);
		
		if(student == null || reservation == null) {
			return null;
		}
		
		rStudent.setReservation(reservation);
		rStudent.setStudents(student);
		
		return new ReservedStudentsResponse(rStudent);
	}
	
	public boolean deleteReservedStuden(Long id) {
		ReservedStudents rStudent = rstdRepo.findById(id).orElse(null);
		if(rStudent == null) {
			return false;	
		}
		rstdRepo.deleteById(id);
		return true;
	}
}
