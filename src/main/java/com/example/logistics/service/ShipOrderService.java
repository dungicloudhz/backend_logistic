package com.example.logistics.service;

import com.example.logistics.domain.ShipOrder;
import com.example.logistics.domain.ShipmentStatus;
import com.example.logistics.dto.CreateOrderRequest;
import com.example.logistics.dto.UpdateOrderStatusRequest;
import com.example.logistics.exception.ResourceNotFoundException;
import com.example.logistics.repository.ShipOrderRepository;
import com.example.logistics.repository.ShipmentStatusRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ShipOrderService {
    private final ShipOrderRepository shipOrderRepository;
    private final ShipmentStatusRepository shipmentStatusRepository;

    public ShipOrderService(ShipOrderRepository shipOrderRepository,
                            ShipmentStatusRepository shipmentStatusRepository) {
        this.shipOrderRepository = shipOrderRepository;
        this.shipmentStatusRepository = shipmentStatusRepository;
    }

    public ShipOrder findById(String orderId) {
        return shipOrderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("ShipOrder not found: " + orderId));
    }

    public List<ShipOrder> findAll() {
        return shipOrderRepository.findAll();
    }

    @Transactional
    public ShipOrder createOrder(CreateOrderRequest request) {
        ShipOrder order = ShipOrder.builder()
                .orderId(request.getOrderId())
                .senderId(request.getSenderId())
                .receiverId(request.getReceiverId())
                .senderAddressId(request.getSenderAddressId())
                .receiverAddressId(request.getReceiverAddressId())
                .goodsId(request.getGoodsId())
                .quantity(request.getQuantity())
                .totalWeight(request.getTotalWeight())
                .totalVolume(request.getTotalVolume())
                .serviceType(request.getServiceType())
                .paymentType(request.getPaymentType())
                .codAmount(request.getCodAmount())
                .shippingFee(request.getShippingFee())
                .insuranceFee(request.getInsuranceFee() == null ? 0.0 : request.getInsuranceFee())
                .originWarehouseId(request.getOriginWarehouseId())
                .destWarehouseId(request.getDestWarehouseId())
                .regionId(request.getRegionId())
                .assignedStaffId(request.getAssignedStaffId())
                .assignedVehicleId(request.getAssignedVehicleId())
                .note(request.getNote())
                .estimatedDelivery(request.getEstimatedDelivery())
                .currentStatus("Created")
                .build();

        ShipOrder saved = shipOrderRepository.save(order);

        shipmentStatusRepository.save(ShipmentStatus.builder()
                .orderId(saved.getOrderId())
                .statusCode("Created")
                .statusName("Đơn hàng được tạo")
                .location(null)
                .warehouseId(saved.getOriginWarehouseId())
                .staffId(saved.getAssignedStaffId())
                .note("Đơn hàng tạo mới")
                .build());

        return saved;
    }

    @Transactional
    public ShipOrder updateOrderStatus(String orderId, UpdateOrderStatusRequest request) {
        ShipOrder order = findById(orderId);
        order.setCurrentStatus(request.getNewStatus());
        if ("Delivered".equalsIgnoreCase(request.getNewStatus())) {
            order.setActualDelivery(java.time.LocalDateTime.now());
        }
        ShipOrder updated = shipOrderRepository.save(order);

        ShipmentStatus status = ShipmentStatus.builder()
                .orderId(orderId)
                .statusCode(request.getNewStatus())
                .statusName(request.getNewStatus())
                .location(request.getLocation())
                .warehouseId(request.getWarehouseId())
                .staffId(request.getStaffId())
                .note(request.getNote())
                .latitude(request.getLatitude())
                .longitude(request.getLongitude())
                .build();
        shipmentStatusRepository.save(status);
        return updated;
    }

    public List<ShipmentStatus> trackOrder(String orderId) {
        findById(orderId);
        return shipmentStatusRepository.findByOrderIdOrderByCreatedAtAsc(orderId);
    }
}
