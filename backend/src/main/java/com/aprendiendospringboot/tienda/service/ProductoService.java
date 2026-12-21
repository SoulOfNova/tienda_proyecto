package com.aprendiendospringboot.tienda.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.aprendiendospringboot.tienda.model.Detalle_pedido;
import com.aprendiendospringboot.tienda.model.Movimiento_inventario;
import com.aprendiendospringboot.tienda.model.Producto;
import com.aprendiendospringboot.tienda.model.Registro_contable;
import com.aprendiendospringboot.tienda.repository.Movimiento_InventarioRepository;
import com.aprendiendospringboot.tienda.repository.ProductoRepository;
import com.aprendiendospringboot.tienda.repository.Registro_ContableRepository;

import jakarta.transaction.Transactional;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;
    private final Movimiento_InventarioRepository movimientoRepository;
    private final Registro_ContableRepository contableRepository;

    public ProductoService(Registro_ContableRepository contableRepository, Movimiento_InventarioRepository movimientoRepository, ProductoRepository productoRepository) {
        this.contableRepository = contableRepository;
        this.movimientoRepository = movimientoRepository;
        this.productoRepository = productoRepository;
    }

    @Transactional
    public Producto registrarEntrada(Integer idProducto, Integer cantidad, String motivo){

        Producto producto = productoRepository.findById(idProducto)
            .orElseThrow(() -> new RuntimeException("El producto no existe"));

        if(cantidad <= 0){
            throw new RuntimeException("La cantidad añadida no puede ser negativa");
        }

        producto.setStockDisponible(producto.getStockDisponible() + cantidad);
        productoRepository.save(producto);

        Movimiento_inventario movimiento = new Movimiento_inventario();
        
        movimiento.setProducto(producto);
        movimiento.setFecha(LocalDateTime.now());
        movimiento.setCantidad(cantidad);
        movimiento.setMotivo(motivo);
        
        movimientoRepository.save(movimiento);

        
        return producto;
    }
}
