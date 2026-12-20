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

import com.aprendiendospringboot.tienda.dto.VentaRequest;
import com.aprendiendospringboot.tienda.model.Pedido;
import com.aprendiendospringboot.tienda.repository.PedidoRepository;
import com.aprendiendospringboot.tienda.service.PedidoService;

@RestController
@RequestMapping("/api/pedidos")
@CrossOrigin(origins = "http://localhost:4200")
public class PedidoController {

    private final PedidoService pedidoService;
    private final PedidoRepository pedidoRepository;


    public PedidoController(PedidoRepository pedidoRepository, PedidoService pedidoService) {
        this.pedidoRepository = pedidoRepository;
        this.pedidoService = pedidoService;
    }

    @GetMapping
    public List<Pedido> listarPedidos() {
        return pedidoRepository.findAll();
    }

    @PostMapping
    public Pedido crearPedido(@RequestBody Pedido pedido) {
        return pedidoRepository.save(pedido);
    }

    @PostMapping("/venta")
    public Pedido registrarVenta(@RequestBody VentaRequest request) {
        return pedidoService.registrarVenta(request.getPedido(), request.getDetalle());
    }

    @DeleteMapping("/{id}")
    public void eliminarPedido(@PathVariable Integer id) {
        pedidoRepository.deleteById(id);
    }

    @PutMapping("/{id}")
    public Pedido actualizarPedido(@PathVariable Integer id, @RequestBody Pedido pedidoActualizado) {
        return pedidoRepository.findById(id).map(pedido -> {
            pedido.setMetodoPago(pedidoActualizado.getMetodoPago());
            pedido.setFecha(pedidoActualizado.getFecha());
            pedido.setEstadoPago(pedidoActualizado.getEstadoPago());
            pedido.setTotal(pedidoActualizado.getTotal());
            return pedidoRepository.save(pedido);
        }).orElse(null);
    }
}