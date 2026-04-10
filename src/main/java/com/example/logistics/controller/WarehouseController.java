package com.example.logistics.controller;

import com.example.logistics.domain.Warehouse;
import com.example.logistics.service.WarehouseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/warehouses")
public class WarehouseController {
    private final WarehouseService warehouseService;

    public WarehouseController(WarehouseService warehouseService) {
        this.warehouseService = warehouseService;
    }

    @GetMapping
    public ResponseEntity<List<Warehouse>> getAllWarehouses() {
        return ResponseEntity.ok(warehouseService.findAll());
    }

    @GetMapping("/{warehouseId}")
    public ResponseEntity<Warehouse> getWarehouse(@PathVariable String warehouseId) {
        return ResponseEntity.ok(warehouseService.findById(warehouseId));
    }

    @PostMapping
    public ResponseEntity<Warehouse> createWarehouse(@RequestBody Warehouse warehouse) {
        return ResponseEntity.ok(warehouseService.save(warehouse));
    }
}
