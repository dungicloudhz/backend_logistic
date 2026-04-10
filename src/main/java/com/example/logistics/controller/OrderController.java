package com.example.logistics.controller;

import com.example.logistics.domain.ShipOrder;
import com.example.logistics.domain.ShipmentStatus;
import com.example.logistics.dto.CreateOrderRequest;
import com.example.logistics.dto.UpdateOrderStatusRequest;
import com.example.logistics.service.ShipOrderService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final ShipOrderService shipOrderService;

    public OrderController(ShipOrderService shipOrderService) {
        this.shipOrderService = shipOrderService;
    }

    @GetMapping
    public ResponseEntity<List<ShipOrder>> getAllOrders() {
        return ResponseEntity.ok(shipOrderService.findAll());
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<ShipOrder> getOrder(@PathVariable String orderId) {
        return ResponseEntity.ok(shipOrderService.findById(orderId));
    }

    @PostMapping
    public ResponseEntity<ShipOrder> createOrder(@Valid @RequestBody CreateOrderRequest request) {
        return ResponseEntity.ok(shipOrderService.createOrder(request));
    }

    @PutMapping("/{orderId}/status")
    public ResponseEntity<ShipOrder> updateStatus(@PathVariable String orderId,
                                                  @Valid @RequestBody UpdateOrderStatusRequest request) {
        return ResponseEntity.ok(shipOrderService.updateOrderStatus(orderId, request));
    }

    @GetMapping("/{orderId}/tracking")
    public ResponseEntity<List<ShipmentStatus>> trackOrder(@PathVariable String orderId) {
        return ResponseEntity.ok(shipOrderService.trackOrder(orderId));
    }
}
