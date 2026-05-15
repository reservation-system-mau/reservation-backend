package com.example.reservation_system.repository;

import com.example.reservation_system.entity.WorkingHour;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.DayOfWeek;
import java.util.List;
import java.util.Optional;

public interface WorkingHourRepository extends JpaRepository<WorkingHour, Long> {

    List<WorkingHour> findByBusinessId(Long businessId);

    Optional<WorkingHour> findByBusinessIdAndDayOfWeek(Long businessId, DayOfWeek dayOfWeek);
}