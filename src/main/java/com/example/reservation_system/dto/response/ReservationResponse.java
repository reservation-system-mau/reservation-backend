package com.example.reservation_system.dto.response;

import com.example.reservation_system.enums.ReservationStatus;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class ReservationResponse {
    private Long id;
    private String userName;
    private String businessName;
    private String serviceName;
    private LocalDate date;
    private LocalTime startTime;
    private LocalTime endTime;
    private ReservationStatus status;
    private String notes;
}