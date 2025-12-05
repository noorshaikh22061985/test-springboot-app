package com.liquid.onlinewater.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.liquid.onlinewater.entity.Water;
public interface WaterRepository extends JpaRepository<Water, Long> {}
