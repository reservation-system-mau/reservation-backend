package com.example.reservation_system.repository;

import com.example.reservation_system.entity.Reservation;
import com.example.reservation_system.enums.ReservationStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    List<Reservation> findByUserId(Long userId);

    List<Reservation> findByBusinessId(Long businessId);

    // Çakışan rezervasyon kontrolu
    boolean existsByBusinessIdAndDateAndStartTimeLessThanAndEndTimeGreaterThan(
            Long businessId,
            LocalDate date,
            LocalTime endTime,
            LocalTime startTime
    );
}