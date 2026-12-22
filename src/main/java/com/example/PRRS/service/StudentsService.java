package com.example.PRRS.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.PRRS.dto.request.StudentRequest;
import com.example.PRRS.dto.response.StudentResponse;
import com.example.PRRS.entity.Students;
import com.example.PRRS.repository.StudentsRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class StudentsService {
	private final StudentsRepository stdRepo;
	
	public List<StudentResponse> getStudents() {
		return stdRepo.findAll().stream().map(StudentResponse::new).toList();
	}
	
	public StudentResponse getStudent(Long id) {
		Students student = stdRepo.findById(id).orElse(null);
		
		if(student == null) {
			return null;
		}
		
		return new StudentResponse(student);
	}
	
	public StudentResponse createStudent(StudentRequest request) {
		if (stdRepo.findById(request.getId()).orElse(null) != null) {
			return null;
		}
		Students student = Students.builder().id(request.getId()).name(request.getName()).build();
		Students result = stdRepo.save(student);
		return new StudentResponse(result);
	}
	
	public StudentResponse updateStudent(StudentRequest request) {
		Students student = stdRepo.findById(request.getId()).orElse(null);
		if (student == null) {
			return null;
		}
		student.setName(request.getName());
		return new StudentResponse(student);
	}
	
	
	public boolean deleteStudent(Long id) {
		Students student = stdRepo.findById(id).orElse(null);
		if(student == null) {
			return false;	
		}
		stdRepo.deleteById(id);
		return true;
	}
}
