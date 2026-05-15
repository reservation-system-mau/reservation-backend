package com.example.reservation_system.dto.response;

import com.example.reservation_system.enums.Sector;
import lombok.Data;

@Data
public class BusinessResponse {
    private Long id;
    private String name;
    private String address;
    private String phone;
    private String email;
    private String description;
    private String imageUrl;
    private Sector sector;
}