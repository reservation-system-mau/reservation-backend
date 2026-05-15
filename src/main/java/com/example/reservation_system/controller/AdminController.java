package com.example.reservation_system.controller;

import com.example.reservation_system.dto.request.BusinessRequest;
import com.example.reservation_system.dto.request.ServiceRequest;
import com.example.reservation_system.dto.request.WorkingHourRequest;
import com.example.reservation_system.dto.response.BusinessResponse;
import com.example.reservation_system.dto.response.ReservationResponse;
import com.example.reservation_system.dto.response.ServiceResponse;
import com.example.reservation_system.dto.response.WorkingHourResponse;
import com.example.reservation_system.service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;

    // ─── REZERVASYON YÖNETİMİ ───────────────────────────────

    // GET /api/admin/reservations
    @GetMapping("/reservations")
    public ResponseEntity<List<ReservationResponse>> getAllReservations() {
        return ResponseEntity.ok(adminService.getAllReservations());
    }

    // PUT /api/admin/reservations/{id}/approve
    @PutMapping("/reservations/{id}/approve")
    public ResponseEntity<ReservationResponse> approveReservation(@PathVariable Long id) {
        return ResponseEntity.ok(adminService.approveReservation(id));
    }

    // PUT /api/admin/reservations/{id}/reject
    @PutMapping("/reservations/{id}/reject")
    public ResponseEntity<ReservationResponse> rejectReservation(@PathVariable Long id) {
        return ResponseEntity.ok(adminService.rejectReservation(id));
    }

    // PUT /api/admin/reservations/{id}/cancel
    @PutMapping("/reservations/{id}/cancel")
    public ResponseEntity<ReservationResponse> cancelReservation(@PathVariable Long id) {
        return ResponseEntity.ok(adminService.cancelReservation(id));
    }

    // ─── İŞLETME YÖNETİMİ ──────────────────────────────────

    // POST /api/admin/businesses
    @PostMapping("/businesses")
    public ResponseEntity<BusinessResponse> addBusiness(@RequestBody BusinessRequest request) {
        return ResponseEntity.ok(adminService.addBusiness(request));
    }

    // PUT /api/admin/businesses/{id}
    @PutMapping("/businesses/{id}")
    public ResponseEntity<BusinessResponse> updateBusiness(@PathVariable Long id,
                                                           @RequestBody BusinessRequest request) {
        return ResponseEntity.ok(adminService.updateBusiness(id, request));
    }

    // DELETE /api/admin/businesses/{id}
    @DeleteMapping("/businesses/{id}")
    public ResponseEntity<Void> deleteBusiness(@PathVariable Long id) {
        adminService.deleteBusiness(id);
        return ResponseEntity.noContent().build();
    }

    // ─── SERVİS YÖNETİMİ ────────────────────────────────────

    // POST /api/admin/businesses/{businessId}/services
    @PostMapping("/businesses/{businessId}/services")
    public ResponseEntity<ServiceResponse> addService(@PathVariable Long businessId,
                                                      @RequestBody ServiceRequest request) {
        return ResponseEntity.ok(adminService.addService(businessId, request));
    }

    // PUT /api/admin/services/{id}
    @PutMapping("/services/{id}")
    public ResponseEntity<ServiceResponse> updateService(@PathVariable Long id,
                                                         @RequestBody ServiceRequest request) {
        return ResponseEntity.ok(adminService.updateService(id, request));
    }

    // DELETE /api/admin/services/{id}
    @DeleteMapping("/services/{id}")
    public ResponseEntity<Void> deleteService(@PathVariable Long id) {
        adminService.deleteService(id);
        return ResponseEntity.noContent().build();
    }

    // ─── ÇALIŞMA SAATLERİ YÖNETİMİ ─────────────────────────

    // POST /api/admin/businesses/{businessId}/working-hours
    @PostMapping("/businesses/{businessId}/working-hours")
    public ResponseEntity<WorkingHourResponse> addWorkingHour(@PathVariable Long businessId,
                                                              @RequestBody WorkingHourRequest request) {
        return ResponseEntity.ok(adminService.addWorkingHour(businessId, request));
    }

    // GET /api/admin/businesses/{businessId}/working-hours
    @GetMapping("/businesses/{businessId}/working-hours")
    public ResponseEntity<List<WorkingHourResponse>> getWorkingHours(@PathVariable Long businessId) {
        return ResponseEntity.ok(adminService.getWorkingHours(businessId));
    }
}