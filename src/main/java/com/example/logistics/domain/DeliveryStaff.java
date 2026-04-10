package com.example.logistics.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "delivery_staff")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DeliveryStaff {
    @Id
    @Column(name = "staff_id", length = 10)
    private String staffId;

    @Column(name = "full_name", nullable = false, length = 150)
    private String fullName;

    @Column(name = "phone", nullable = false, length = 15, unique = true)
    private String phone;

    @Column(name = "email", length = 200)
    private String email;

    @Column(name = "identity_card", nullable = false, length = 15, unique = true)
    private String identityCard;

    @Column(name = "license_number", length = 20)
    private String licenseNumber;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "region_id", nullable = false)
    private Region region;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "warehouse_id", nullable = false)
    private Warehouse warehouse;

    @Column(name = "staff_type", nullable = false, length = 20)
    private String staffType = "Shipper";

    @Column(name = "status", nullable = false, length = 20)
    private String status = "Active";

    @Column(name = "hire_date")
    private java.time.LocalDate hireDate;

    @Column(name = "total_deliveries", nullable = false)
    private Integer totalDeliveries = 0;

    @Column(name = "success_rate", nullable = false)
    private Double successRate = 100.0;

    @Column(name = "rating", nullable = false)
    private Double rating = 5.0;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive = true;
}
