package com.example.logistics.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "ship_order")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ShipOrder {
    @Id
    @Column(name = "order_id", length = 15)
    private String orderId;

    @Column(name = "sender_id", length = 12, nullable = false)
    private String senderId;

    @Column(name = "receiver_id", length = 12, nullable = false)
    private String receiverId;

    @Column(name = "sender_address_id", length = 12, nullable = false)
    private String senderAddressId;

    @Column(name = "receiver_address_id", length = 12, nullable = false)
    private String receiverAddressId;

    @Column(name = "goods_id", length = 10, nullable = false)
    private String goodsId;

    @Column(name = "quantity", nullable = false)
    private Integer quantity = 1;

    @Column(name = "total_weight", nullable = false)
    private Double totalWeight;

    @Column(name = "total_volume")
    private Double totalVolume;

    @Column(name = "service_type", nullable = false, length = 20)
    private String serviceType = "Standard";

    @Column(name = "payment_type", nullable = false, length = 20)
    private String paymentType = "Prepaid";

    @Column(name = "cod_amount")
    private Double codAmount;

    @Column(name = "shipping_fee", nullable = false)
    private Double shippingFee = 0.0;

    @Column(name = "insurance_fee", nullable = false)
    private Double insuranceFee = 0.0;

    @Column(name = "origin_warehouse_id", length = 10, nullable = false)
    private String originWarehouseId;

    @Column(name = "dest_warehouse_id", length = 10, nullable = false)
    private String destWarehouseId;

    @Column(name = "region_id", nullable = false)
    private Integer regionId;

    @Column(name = "current_status", nullable = false, length = 30)
    private String currentStatus = "Created";

    @Column(name = "assigned_staff_id", length = 10)
    private String assignedStaffId;

    @Column(name = "assigned_vehicle_id", length = 10)
    private String assignedVehicleId;

    @Column(name = "note", length = 500)
    private String note;

    @Column(name = "estimated_delivery")
    private LocalDate estimatedDelivery;

    @Column(name = "actual_delivery")
    private LocalDateTime actualDelivery;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();
        updatedAt = createdAt;
    }

    @PreUpdate
    public void preUpdate() {
        updatedAt = LocalDateTime.now();
    }

    public Double getTotalFee() {
        return (shippingFee == null ? 0.0 : shippingFee)
                + (insuranceFee == null ? 0.0 : insuranceFee);
    }
}
