package com.example.reservation_system.controller;

import com.example.reservation_system.dto.response.BusinessResponse;
import com.example.reservation_system.dto.response.ServiceResponse;
import com.example.reservation_system.enums.Sector;
import com.example.reservation_system.service.BusinessService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@RestController
@RequestMapping("/api/businesses")
@RequiredArgsConstructor
public class BusinessController {

    private final BusinessService businessService;

    // GET /api/businesses
    @GetMapping
    public ResponseEntity<List<BusinessResponse>> getAllBusinesses() {
        return ResponseEntity.ok(businessService.getAllBusinesses());
    }

    // GET /api/businesses/sector/{sector}
    @GetMapping("/sector/{sector}")
    public ResponseEntity<List<BusinessResponse>> getBusinessesBySector(
            @PathVariable Sector sector) {
        return ResponseEntity.ok(businessService.getBusinessesBySector(sector));
    }

    // GET /api/businesses/{id}
    @GetMapping("/{id}")
    public ResponseEntity<BusinessResponse> getBusinessById(@PathVariable Long id) {
        return ResponseEntity.ok(businessService.getBusinessById(id));
    }

    // GET /api/businesses/{id}/services
    @GetMapping("/{id}/services")
    public ResponseEntity<List<ServiceResponse>> getServicesByBusiness(
            @PathVariable Long id) {
        return ResponseEntity.ok(businessService.getServicesByBusiness(id));
    }

    // GET /api/businesses/{id}/available-slots?serviceId=&date=
    @GetMapping("/{id}/available-slots")
    public ResponseEntity<List<LocalTime>> getAvailableSlots(
            @PathVariable Long id,
            @RequestParam Long serviceId,
            @RequestParam LocalDate date) {
        return ResponseEntity.ok(businessService.getAvailableSlots(id, serviceId, date));
    }
}