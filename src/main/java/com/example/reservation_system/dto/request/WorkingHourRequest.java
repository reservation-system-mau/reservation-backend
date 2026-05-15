package com.example.reservation_system.dto.request;

import lombok.Data;
import java.time.DayOfWeek;
import java.time.LocalTime;

@Data
public class WorkingHourRequest {
    private DayOfWeek dayOfWeek;
    private LocalTime openTime;
    private LocalTime closeTime;
    private boolean isOpen;
}