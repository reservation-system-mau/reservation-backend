package com.example.reservation_system.dto.request;

import lombok.Data;

@Data
public class ServiceRequest {
    private String name;
    private String description;
    private Double price;
    private Integer durationMinutes;
}