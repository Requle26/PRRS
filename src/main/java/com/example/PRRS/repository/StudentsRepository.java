package com.example.PRRS.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.PRRS.entity.Students;

public interface StudentsRepository extends JpaRepository<Students, Long> {

}
