package com.example.logistics.service;

import com.example.logistics.domain.Region;
import com.example.logistics.exception.ResourceNotFoundException;
import com.example.logistics.repository.RegionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RegionService {
    private final RegionRepository regionRepository;

    public RegionService(RegionRepository regionRepository) {
        this.regionRepository = regionRepository;
    }

    public List<Region> findAll() {
        return regionRepository.findAll();
    }

    public Region findById(Integer regionId) {
        return regionRepository.findById(regionId)
                .orElseThrow(() -> new ResourceNotFoundException("Region not found: " + regionId));
    }

    public Region save(Region region) {
        return regionRepository.save(region);
    }
}
