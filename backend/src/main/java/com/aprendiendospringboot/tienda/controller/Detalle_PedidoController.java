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

import com.aprendiendospringboot.tienda.model.Detalle_pedido;
import com.aprendiendospringboot.tienda.repository.Detalle_PedidoRepository;

@RestController
@RequestMapping("/api/detalle_pedidos")
@CrossOrigin(origins = "http://localhost:4200")
public class Detalle_PedidoController {

    private final Detalle_PedidoRepository detalleRepository;

    public Detalle_PedidoController(Detalle_PedidoRepository detalleRepository) {
        this.detalleRepository = detalleRepository;
    }

    @GetMapping
    public List<Detalle_pedido> listaDetalles() {
        return detalleRepository.findAll();
    }

    @PostMapping
    public Detalle_pedido crearDetalle(@RequestBody Detalle_pedido detallePedido) {
        return detalleRepository.save(detallePedido);
    }

    @DeleteMapping("/{id}")
    public void eliminarDetalle(@PathVariable Integer id) {
        detalleRepository.deleteById(id);
    }

    @PutMapping("/{id}")
    public Detalle_pedido actualizarDetalle(@PathVariable Integer id, @RequestBody Detalle_pedido detalleActual) {
        return detalleRepository.findById(id).map(detallePedido -> {
            detallePedido.setUnidades(detalleActual.getUnidades());
            detallePedido.setPrecioUnidad(detalleActual.getPrecioUnidad());
            return detalleRepository.save(detallePedido);
        }).orElse(null);
    }
}
