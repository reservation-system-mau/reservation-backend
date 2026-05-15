package com.example.reservation_system.entity;

import com.example.reservation_system.enums.Sector;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "businesses")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Business {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String address;

    private String phone;

    @Column(unique = true)
    private String email;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Sector sector;

    private String description;

    private String imageUrl;

    @OneToMany(mappedBy = "business", cascade = CascadeType.ALL)
    private List<ServiceEntity> services;

    @OneToMany(mappedBy = "business", cascade = CascadeType.ALL)
    private List<WorkingHour> workingHours;
}