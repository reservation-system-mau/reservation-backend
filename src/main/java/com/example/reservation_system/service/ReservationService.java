package com.example.reservation_system.service;

import com.example.reservation_system.dto.request.ReservationRequest;
import com.example.reservation_system.dto.response.ReservationResponse;
import com.example.reservation_system.entity.Business;
import com.example.reservation_system.entity.Reservation;
import com.example.reservation_system.entity.ServiceEntity;
import com.example.reservation_system.entity.User;
import com.example.reservation_system.enums.ReservationStatus;
import com.example.reservation_system.repository.BusinessRepository;
import com.example.reservation_system.repository.ReservationRepository;
import com.example.reservation_system.repository.ServiceRepository;
import com.example.reservation_system.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final UserRepository userRepository;
    private final BusinessRepository businessRepository;
    private final ServiceRepository serviceRepository;

    // Rezervasyon oluştur
    public ReservationResponse createReservation(ReservationRequest request) {

        // Giriş yapan kullanıcıyı bul
        String email = SecurityContextHolder.getContext()
                .getAuthentication().getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Kullanıcı bulunamadı!"));

        Business business = businessRepository.findById(request.getBusinessId())
                .orElseThrow(() -> new RuntimeException("İşletme bulunamadı!"));

        ServiceEntity service = serviceRepository.findById(request.getServiceId())
                .orElseThrow(() -> new RuntimeException("Servis bulunamadı!"));

        // EndTime hesapla
        LocalTime endTime = request.getStartTime()
                .plusMinutes(service.getDurationMinutes());

        // Çakışma kontrolü
        boolean isBooked = reservationRepository
                .existsByBusinessIdAndDateAndStartTimeLessThanAndEndTimeGreaterThan(
                        business.getId(),
                        request.getDate(),
                        endTime,
                        request.getStartTime());

        if (isBooked) {
            throw new RuntimeException("Bu saat dilimi dolu!");
        }

        // Rezervasyonu kaydet
        Reservation reservation = Reservation.builder()
                .user(user)
                .business(business)
                .service(service)
                .date(request.getDate())
                .startTime(request.getStartTime())
                .endTime(endTime)
                .status(ReservationStatus.PENDING)
                .notes(request.getNotes())
                .build();

        reservationRepository.save(reservation);
        return toReservationResponse(reservation);
    }

    // Kendi rezervasyonlarını getir
    public List<ReservationResponse> getMyReservations() {
        String email = SecurityContextHolder.getContext()
                .getAuthentication().getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Kullanıcı bulunamadı!"));

        return reservationRepository.findByUserId(user.getId())
                .stream()
                .map(this::toReservationResponse)
                .collect(Collectors.toList());
    }

    // Rezervasyonu iptal et
    public ReservationResponse cancelReservation(Long id) {
        String email = SecurityContextHolder.getContext()
                .getAuthentication().getName();

        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Rezervasyon bulunamadı!"));

        // Sadece kendi rezervasyonunu iptal edebilir
        if (!reservation.getUser().getEmail().equals(email)) {
            throw new RuntimeException("Bu rezervasyonu iptal etme yetkiniz yok!");
        }

        reservation.setStatus(ReservationStatus.CANCELLED);
        reservationRepository.save(reservation);
        return toReservationResponse(reservation);
    }

    // Reservation → ReservationResponse
    public ReservationResponse toReservationResponse(Reservation reservation) {
        ReservationResponse response = new ReservationResponse();
        response.setId(reservation.getId());
        response.setUserName(reservation.getUser().getFullName());
        response.setBusinessName(reservation.getBusiness().getName());
        response.setServiceName(reservation.getService().getName());
        response.setDate(reservation.getDate());
        response.setStartTime(reservation.getStartTime());
        response.setEndTime(reservation.getEndTime());
        response.setStatus(reservation.getStatus());
        response.setNotes(reservation.getNotes());
        return response;
    }
}