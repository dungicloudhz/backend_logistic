package com.example.logistics.repository;

import com.example.logistics.domain.ShipmentStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ShipmentStatusRepository extends JpaRepository<ShipmentStatus, Long> {
    List<ShipmentStatus> findByOrderIdOrderByCreatedAtAsc(String orderId);
}
