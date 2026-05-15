package com.example.reservation_system.service;

import com.example.reservation_system.dto.request.WorkingHourRequest;
import com.example.reservation_system.dto.response.BusinessResponse;
import com.example.reservation_system.dto.response.ServiceResponse;
import com.example.reservation_system.dto.response.WorkingHourResponse;
import com.example.reservation_system.entity.Business;
import com.example.reservation_system.entity.ServiceEntity;
import com.example.reservation_system.entity.WorkingHour;
import com.example.reservation_system.enums.Sector;
import com.example.reservation_system.repository.BusinessRepository;
import com.example.reservation_system.repository.ReservationRepository;
import com.example.reservation_system.repository.ServiceRepository;
import com.example.reservation_system.repository.WorkingHourRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BusinessService {

    private final BusinessRepository businessRepository;
    private final ServiceRepository serviceRepository;
    private final WorkingHourRepository workingHourRepository;
    private final ReservationRepository reservationRepository;

    // Tüm işletmeleri getir
    public List<BusinessResponse> getAllBusinesses() {
        return businessRepository.findAll()
                .stream()
                .map(this::toBusinessResponse)
                .collect(Collectors.toList());
    }

    // Sektöre göre işletmeleri getir
    public List<BusinessResponse> getBusinessesBySector(Sector sector) {
        return businessRepository.findBySector(sector)
                .stream()
                .map(this::toBusinessResponse)
                .collect(Collectors.toList());
    }

    // Tek işletme getir
    public BusinessResponse getBusinessById(Long id) {
        Business business = businessRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("İşletme bulunamadı!"));
        return toBusinessResponse(business);
    }

    // İşletmenin servislerini getir
    public List<ServiceResponse> getServicesByBusiness(Long businessId) {
        return serviceRepository.findByBusinessId(businessId)
                .stream()
                .map(this::toServiceResponse)
                .collect(Collectors.toList());
    }

    // Müsait slotları hesapla
    public List<LocalTime> getAvailableSlots(Long businessId, Long serviceId, LocalDate date) {

        // Servisi bul
        ServiceEntity service = serviceRepository.findById(serviceId)
                .orElseThrow(() -> new RuntimeException("Servis bulunamadı!"));

        // O gün çalışma saatlerini bul
        WorkingHour workingHour = workingHourRepository
                .findByBusinessIdAndDayOfWeek(businessId, date.getDayOfWeek())
                .orElseThrow(() -> new RuntimeException("Çalışma saati bulunamadı!"));

        // İşletme o gün kapalıysa boş liste döndür
        if (!workingHour.isOpen()) {
            return new ArrayList<>();
        }

        List<LocalTime> availableSlots = new ArrayList<>();
        LocalTime current = workingHour.getOpenTime();
        LocalTime closeTime = workingHour.getCloseTime();
        int duration = service.getDurationMinutes();

        // Slotları hesapla
        while (!current.plusMinutes(duration).isAfter(closeTime)) {
            LocalTime slotEnd = current.plusMinutes(duration);

            // Bu slot dolu mu kontrol et
            boolean isBooked = reservationRepository
                    .existsByBusinessIdAndDateAndStartTimeLessThanAndEndTimeGreaterThan(
                            businessId, date, slotEnd, current);

            if (!isBooked) {
                availableSlots.add(current);
            }

            current = current.plusMinutes(duration);
        }

        return availableSlots;
    }

    // Business → BusinessResponse
    public BusinessResponse toBusinessResponse(Business business) {
        BusinessResponse response = new BusinessResponse();
        response.setId(business.getId());
        response.setName(business.getName());
        response.setAddress(business.getAddress());
        response.setPhone(business.getPhone());
        response.setEmail(business.getEmail());
        response.setDescription(business.getDescription());
        response.setImageUrl(business.getImageUrl());
        response.setSector(business.getSector());
        return response;
    }

    // ServiceEntity → ServiceResponse
    public ServiceResponse toServiceResponse(ServiceEntity service) {
        ServiceResponse response = new ServiceResponse();
        response.setId(service.getId());
        response.setName(service.getName());
        response.setDescription(service.getDescription());
        response.setPrice(service.getPrice());
        response.setDurationMinutes(service.getDurationMinutes());
        response.setBusinessId(service.getBusiness().getId());
        response.setBusinessName(service.getBusiness().getName());
        return response;
    }

    // WorkingHour → WorkingHourResponse
    public WorkingHourResponse toWorkingHourResponse(WorkingHour wh) {
        WorkingHourResponse response = new WorkingHourResponse();
        response.setId(wh.getId());
        response.setDayOfWeek(wh.getDayOfWeek());
        response.setOpenTime(wh.getOpenTime());
        response.setCloseTime(wh.getCloseTime());
        response.setOpen(wh.isOpen());
        return response;
    }
}