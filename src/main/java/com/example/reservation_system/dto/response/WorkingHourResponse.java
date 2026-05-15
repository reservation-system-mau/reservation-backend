package com.example.reservation_system.dto.response;

import lombok.Data;
import java.time.DayOfWeek;
import java.time.LocalTime;

@Data
public class WorkingHourResponse {
    private Long id;
    private DayOfWeek dayOfWeek;
    private LocalTime openTime;
    private LocalTime closeTime;
    private boolean isOpen;
}