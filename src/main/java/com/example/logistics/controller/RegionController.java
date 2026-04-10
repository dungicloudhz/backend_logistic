package com.example.logistics.controller;

import com.example.logistics.domain.Region;
import com.example.logistics.service.RegionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/regions")
public class RegionController {
    private final RegionService regionService;

    public RegionController(RegionService regionService) {
        this.regionService = regionService;
    }

    @GetMapping
    public ResponseEntity<List<Region>> getAllRegions() {
        return ResponseEntity.ok(regionService.findAll());
    }

    @GetMapping("/{regionId}")
    public ResponseEntity<Region> getRegion(@PathVariable Integer regionId) {
        return ResponseEntity.ok(regionService.findById(regionId));
    }

    @PostMapping
    public ResponseEntity<Region> createRegion(@RequestBody Region region) {
        return ResponseEntity.ok(regionService.save(region));
    }
}
