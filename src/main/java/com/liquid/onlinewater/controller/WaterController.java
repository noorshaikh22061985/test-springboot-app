package com.liquid.onlinewater.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.liquid.onlinewater.entity.Water;
import com.liquid.onlinewater.service.WaterService;

import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/water")
@RequiredArgsConstructor
public class WaterController {

	private final WaterService service;

	@Autowired
	public WaterController(WaterService service) {
		this.service = service;
	}

	@GetMapping
	public List<Water> getAll() {
		return service.getAll();
	}

	@GetMapping("/{id}")
	public Water getById(@PathVariable Long id) {
		return service.getById(id);
	}

	@PostMapping
	public Water create(@RequestBody Water water) {
		return service.create(water);
	}

	@PutMapping("/{id}")
	public Water update(@PathVariable Long id, @RequestBody Water water) {
		return service.update(id, water);
	}

	@DeleteMapping("/{id}")
	public void delete(@PathVariable Long id) {
		service.delete(id);
	}
}