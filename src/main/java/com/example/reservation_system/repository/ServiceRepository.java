package com.example.reservation_system.repository;

import com.example.reservation_system.entity.ServiceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ServiceRepository extends JpaRepository<ServiceEntity, Long> {

    List<ServiceEntity> findByBusinessId(Long businessId);
}