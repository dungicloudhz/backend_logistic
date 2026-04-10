package com.example.logistics.repository;

import com.example.logistics.domain.ShipOrder;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ShipOrderRepository extends JpaRepository<ShipOrder, String> {
}
