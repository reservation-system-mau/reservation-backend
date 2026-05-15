package com.example.reservation_system.repository;

import com.example.reservation_system.entity.Business;
import com.example.reservation_system.enums.Sector;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BusinessRepository extends JpaRepository<Business, Long> {

    List<Business> findBySector(Sector sector);
}