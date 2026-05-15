package com.example.reservation_system.dto.request;

import com.example.reservation_system.enums.Sector;
import lombok.Data;

@Data
public class BusinessRequest {
    private String name;
    private String address;
    private String phone;
    private String email;
    private String description;
    private String imageUrl;
    private Sector sector;
}