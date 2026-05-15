package com.example.reservation_system.dto.response;

import lombok.Data;

@Data
public class ServiceResponse {
    private Long id;
    private String name;
    private String description;
    private Double price;
    private Integer durationMinutes;
    private Long businessId;
    private String businessName;
}