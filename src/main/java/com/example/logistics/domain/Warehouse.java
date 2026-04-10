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
@Table(name = "warehouse")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Warehouse {
    @Id
    @Column(name = "warehouse_id", length = 10)
    private String warehouseId;

    @Column(name = "warehouse_name", nullable = false, length = 200)
    private String warehouseName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "region_id", nullable = false)
    private Region region;

    @Column(name = "address", nullable = false, length = 300)
    private String address;

    @Column(name = "province", nullable = false, length = 100)
    private String province;

    @Column(name = "capacity", nullable = false)
    private Integer capacity = 0;

    @Column(name = "current_load", nullable = false)
    private Integer currentLoad = 0;

    @Column(name = "manager_name", length = 100)
    private String managerName;

    @Column(name = "phone", length = 15)
    private String phone;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive = true;
}
