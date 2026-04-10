package com.example.logistics.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateOrderStatusRequest {
    @NotBlank
    private String newStatus;

    private String location;
    private String warehouseId;
    private String staffId;
    private String note;
    private Double latitude;
    private Double longitude;
}
