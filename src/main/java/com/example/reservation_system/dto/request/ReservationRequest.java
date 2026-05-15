package com.example.reservation_system.dto.request;

import lombok.Data;
import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class ReservationRequest {
    private Long businessId;
    private Long serviceId;
    private LocalDate date;
    private LocalTime startTime;
    private String notes;
}