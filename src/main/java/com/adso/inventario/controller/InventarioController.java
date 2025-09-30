package com.adso.inventario.controller;


import com.adso.inventario.model.Inventario;
import com.adso.inventario.services.InventarioService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/inventario")

@CrossOrigin
public class InventarioController {
	private final InventarioService inventarioService;

	public InventarioController(InventarioService inventarioService) {
		this.inventarioService = inventarioService;
	}

	@PostMapping
	public Inventario crear(@RequestBody Inventario inventario) {
		return inventarioService.crear(inventario);
	}

	@GetMapping
	public List<Inventario> listar() {
		return inventarioService.listar();
	}

	@GetMapping("/{id}")
	public Inventario obtener(@PathVariable Long id) {
		return inventarioService.obtenerPorId(id).orElse(null);
	}

	@PutMapping("/{id}")
	public Inventario actualizar(@PathVariable Long id, @RequestBody Inventario cambios) {
		return inventarioService.actualizar(id, cambios).orElse(null);
	}

	@DeleteMapping("/{id}")
	public boolean eliminar(@PathVariable Long id) {
		return inventarioService.eliminar(id);
	}
}
