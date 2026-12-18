package com.aprendiendospringboot.tienda.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aprendiendospringboot.tienda.model.Movimiento_inventario;
import com.aprendiendospringboot.tienda.repository.Movimiento_InventarioRepository;

@RestController
@RequestMapping("/api/movimiento_inventario")
@CrossOrigin(origins = "http://localhost:4200")
public class Movimiento_InventarioController {

    private final Movimiento_InventarioRepository movimientoRepository;

    public Movimiento_InventarioController(Movimiento_InventarioRepository movimientoRepository) {
        this.movimientoRepository = movimientoRepository;
    }

    @GetMapping
    public List<Movimiento_inventario> listarMovimientos() {
        return movimientoRepository.findAll();
    }

    @PostMapping
    public Movimiento_inventario crearMovimiento(@RequestBody Movimiento_inventario movimientoInventario) {
        return movimientoRepository.save(movimientoInventario);
    }

    @DeleteMapping("/{id}")
    public void eliminarMovimiento(@PathVariable Integer id) {
        movimientoRepository.deleteById(id);
    }

    @PutMapping("/{id}")
    public Movimiento_inventario actualizarMovimiento(@PathVariable Integer id, @RequestBody Movimiento_inventario movimientoActual) {
        return movimientoRepository.findById(id).map(movimientoInventario -> {
            movimientoInventario.setFecha(movimientoActual.getFecha());
            movimientoInventario.setCantidad(movimientoActual.getCantidad());
            movimientoInventario.setMotivo(movimientoActual.getMotivo());
            return movimientoRepository.save(movimientoInventario);
        }).orElse(null);
    }
}
