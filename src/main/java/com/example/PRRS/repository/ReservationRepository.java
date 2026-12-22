package com.example.PRRS.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.PRRS.entity.Reservation;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
	@Query("select r.id from Reservation r where r.practiceRoom.id = :roomId and r.startTime < :end and r.endTime > :start")	
	List<Reservation> search(@Param("start")LocalDateTime start, @Param("end")LocalDateTime end, @Param("roomId")Long roomId);
}
