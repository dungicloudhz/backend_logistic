package com.example.logistics.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "goods")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Goods {
    @Id
    @Column(name = "goods_id", length = 10)
    private String goodsId;

    @Column(name = "goods_name", nullable = false, length = 200)
    private String goodsName;

    @Column(name = "goods_category", nullable = false, length = 50)
    private String goodsCategory;

    @Column(name = "unit", nullable = false, length = 20)
    private String unit = "Kiện";

    @Column(name = "weight", nullable = false)
    private Double weight;

    @Column(name = "length")
    private Double length;

    @Column(name = "width")
    private Double width;

    @Column(name = "height")
    private Double height;

    @Column(name = "declared_value")
    private Double declaredValue;

    @Column(name = "requires_cooling", nullable = false)
    private Boolean requiresCooling = false;

    @Column(name = "is_fragile", nullable = false)
    private Boolean isFragile = false;

    @Column(name = "is_dangerous", nullable = false)
    private Boolean isDangerous = false;

    @Column(name = "storage_note", length = 300)
    private String storageNote;
}
