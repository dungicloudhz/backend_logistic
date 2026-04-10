package com.example.logistics.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateOrderRequest {
    @NotBlank
    private String orderId;

    @NotBlank
    private String senderId;

    @NotBlank
    private String receiverId;

    @NotBlank
    private String senderAddressId;

    @NotBlank
    private String receiverAddressId;

    @NotBlank
    private String goodsId;

    @NotNull
    @DecimalMin("1")
    private Integer quantity;

    @NotNull
    @DecimalMin("0.01")
    private Double totalWeight;

    private Double totalVolume;

    @NotBlank
    private String serviceType;

    @NotBlank
    private String paymentType;

    private Double codAmount;

    @NotNull
    @DecimalMin("0.0")
    private Double shippingFee;

    private Double insuranceFee;

    @NotBlank
    private String originWarehouseId;

    @NotBlank
    private String destWarehouseId;

    @NotNull
    private Integer regionId;

    private String assignedStaffId;
    private String assignedVehicleId;
    private String note;
    private LocalDate estimatedDelivery;
}
