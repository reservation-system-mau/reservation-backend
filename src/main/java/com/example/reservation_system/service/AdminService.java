package com.example.reservation_system.service;

import com.example.reservation_system.dto.request.BusinessRequest;
import com.example.reservation_system.dto.request.ServiceRequest;
import com.example.reservation_system.dto.request.WorkingHourRequest;
import com.example.reservation_system.dto.response.BusinessResponse;
import com.example.reservation_system.dto.response.ReservationResponse;
import com.example.reservation_system.dto.response.ServiceResponse;
import com.example.reservation_system.dto.response.WorkingHourResponse;
import com.example.reservation_system.entity.Business;
import com.example.reservation_system.entity.Reservation;
import com.example.reservation_system.entity.ServiceEntity;
import com.example.reservation_system.entity.WorkingHour;
import com.example.reservation_system.enums.ReservationStatus;
import com.example.reservation_system.repository.BusinessRepository;
import com.example.reservation_system.repository.ReservationRepository;
import com.example.reservation_system.repository.ServiceRepository;
import com.example.reservation_system.repository.WorkingHourRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AdminService {

    private final BusinessRepository businessRepository;
    private final ServiceRepository serviceRepository;
    private final ReservationRepository reservationRepository;
    private final WorkingHourRepository workingHourRepository;
    private final BusinessService businessService;
    private final ReservationService reservationService;

    // ─── REZERVASYON YÖNETİMİ ───────────────────────────────

    // Tüm rezervasyonları getir
    public List<ReservationResponse> getAllReservations() {
        return reservationRepository.findAll()
                .stream()
                .map(reservationService::toReservationResponse)
                .collect(Collectors.toList());
    }

    // Rezervasyonu onayla
    public ReservationResponse approveReservation(Long id) {
        return updateReservationStatus(id, ReservationStatus.APPROVED);
    }

    // Rezervasyonu reddet
    public ReservationResponse rejectReservation(Long id) {
        return updateReservationStatus(id, ReservationStatus.REJECTED);
    }

    // Rezervasyonu iptal et
    public ReservationResponse cancelReservation(Long id) {
        return updateReservationStatus(id, ReservationStatus.CANCELLED);
    }

    private ReservationResponse updateReservationStatus(Long id, ReservationStatus status) {
        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Rezervasyon bulunamadı!"));
        reservation.setStatus(status);
        reservationRepository.save(reservation);
        return reservationService.toReservationResponse(reservation);
    }

    // ─── İŞLETME YÖNETİMİ ──────────────────────────────────

    // Yeni işletme ekle
    public BusinessResponse addBusiness(BusinessRequest request) {
        Business business = Business.builder()
                .name(request.getName())
                .address(request.getAddress())
                .phone(request.getPhone())
                .email(request.getEmail())
                .description(request.getDescription())
                .imageUrl(request.getImageUrl())
                .sector(request.getSector())
                .build();
        businessRepository.save(business);
        return businessService.toBusinessResponse(business);
    }

    // İşletme güncelle
    public BusinessResponse updateBusiness(Long id, BusinessRequest request) {
        Business business = businessRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("İşletme bulunamadı!"));
        business.setName(request.getName());
        business.setAddress(request.getAddress());
        business.setPhone(request.getPhone());
        business.setEmail(request.getEmail());
        business.setDescription(request.getDescription());
        business.setImageUrl(request.getImageUrl());
        business.setSector(request.getSector());
        businessRepository.save(business);
        return businessService.toBusinessResponse(business);
    }

    // İşletme sil
    public void deleteBusiness(Long id) {
        businessRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("İşletme bulunamadı!"));
        businessRepository.deleteById(id);
    }

    // ─── SERVİS YÖNETİMİ ────────────────────────────────────

    // Servisi ekle
    public ServiceResponse addService(Long businessId, ServiceRequest request) {
        Business business = businessRepository.findById(businessId)
                .orElseThrow(() -> new RuntimeException("İşletme bulunamadı!"));

        ServiceEntity service = ServiceEntity.builder()
                .name(request.getName())
                .description(request.getDescription())
                .price(request.getPrice())
                .durationMinutes(request.getDurationMinutes())
                .business(business)
                .build();

        serviceRepository.save(service);
        return businessService.toServiceResponse(service);
    }

    // Servisi güncelle
    public ServiceResponse updateService(Long id, ServiceRequest request) {
        ServiceEntity service = serviceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Servis bulunamadı!"));
        service.setName(request.getName());
        service.setDescription(request.getDescription());
        service.setPrice(request.getPrice());
        service.setDurationMinutes(request.getDurationMinutes());
        serviceRepository.save(service);
        return businessService.toServiceResponse(service);
    }

    // Servisi sil
    public void deleteService(Long id) {
        serviceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Servis bulunamadı!"));
        serviceRepository.deleteById(id);
    }

    // ─── ÇALIŞMA SAATLERİ YÖNETİMİ ─────────────────────────

    // Çalışma saati ekle
    public WorkingHourResponse addWorkingHour(Long businessId, WorkingHourRequest request) {
        Business business = businessRepository.findById(businessId)
                .orElseThrow(() -> new RuntimeException("İşletme bulunamadı!"));

        WorkingHour workingHour = WorkingHour.builder()
                .business(business)
                .dayOfWeek(request.getDayOfWeek())
                .openTime(request.getOpenTime())
                .closeTime(request.getCloseTime())
                .isOpen(request.isOpen())
                .build();

        workingHourRepository.save(workingHour);
        return businessService.toWorkingHourResponse(workingHour);
    }

    // Çalışma saatlerini getir
    public List<WorkingHourResponse> getWorkingHours(Long businessId) {
        return workingHourRepository.findByBusinessId(businessId)
                .stream()
                .map(businessService::toWorkingHourResponse)
                .collect(Collectors.toList());
    }
}