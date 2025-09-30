package com.adso.inventario.services;

import com.adso.inventario.model.Inventario;
import com.adso.inventario.repository.InventarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class InventarioService {
    private final InventarioRepository inventarioRepository;

    public InventarioService(InventarioRepository inventarioRepository) {
        this.inventarioRepository = inventarioRepository;
    }

    public Inventario crear(Inventario inventario) {
        return inventarioRepository.save(inventario);
    }

    public List<Inventario> listar() {
        return inventarioRepository.findAll();
    }

    public Optional<Inventario> obtenerPorId(Long id) {
        return inventarioRepository.findById(id);
    }

    public Optional<Inventario> actualizar(Long id, Inventario cambios) {
        return inventarioRepository.findById(id).map(actual -> {
            actual.setObjeto(cambios.getObjeto());
            actual.setDescripcion(cambios.getDescripcion());
            actual.setPesoKg(cambios.getPesoKg());
            actual.setTamano(cambios.getTamano());
            actual.setMarca(cambios.getMarca());
            actual.setFechaIngreso(cambios.getFechaIngreso());
            actual.setCantidad(cambios.getCantidad());
            return inventarioRepository.save(actual);
        });
    }

    public boolean eliminar(Long id) {
        if (inventarioRepository.existsById(id)) {
            inventarioRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
