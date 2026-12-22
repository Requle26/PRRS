package com.example.PRRS.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.PRRS.entity.ReservedStudents;

public interface ReservedStudentsRepository extends JpaRepository<ReservedStudents, Long> {

}
