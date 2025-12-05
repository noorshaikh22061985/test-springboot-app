package com.liquid.onlinewater.service;
import java.util.List;

import org.springframework.stereotype.Service;

import com.liquid.onlinewater.entity.Water;
import com.liquid.onlinewater.repository.WaterRepository;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class WaterService {

    private final WaterRepository repo;

    public WaterService(WaterRepository repo) {
        this.repo = repo;
    }

    public List<Water> getAll() {
        return repo.findAll();
    }

    public Water getById(Long id) {
        return repo.findById(id)
            .orElseThrow(() -> new RuntimeException("Not found: " + id));
    }

    public Water create(Water water) {
        return repo.save(water);
    }

    public Water update(Long id, Water water) {
        Water existing = getById(id);
        existing.setBrand(water.getBrand());
        existing.setLitres(water.getLitres());
        existing.setPrice(water.getPrice());
        return repo.save(existing);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
