package com.aprendiendospringboot.tienda.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.aprendiendospringboot.tienda.model.Detalle_pedido;
import com.aprendiendospringboot.tienda.model.Movimiento_inventario;
import com.aprendiendospringboot.tienda.model.Pedido;
import com.aprendiendospringboot.tienda.model.Producto;
import com.aprendiendospringboot.tienda.model.Registro_contable;
import com.aprendiendospringboot.tienda.repository.Detalle_PedidoRepository;
import com.aprendiendospringboot.tienda.repository.Movimiento_InventarioRepository;
import com.aprendiendospringboot.tienda.repository.PedidoRepository;
import com.aprendiendospringboot.tienda.repository.ProductoRepository;
import com.aprendiendospringboot.tienda.repository.Registro_ContableRepository;


@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final Detalle_PedidoRepository detalleRepository;
    private final ProductoRepository productoRepository;
    private final Movimiento_InventarioRepository movimientoRepository;
    private final Registro_ContableRepository contableRepository;

    public PedidoService(PedidoRepository pedidoRepository, Detalle_PedidoRepository detalleRepository,
            ProductoRepository productoRepository, Movimiento_InventarioRepository movimientoRepository,
            Registro_ContableRepository contableRepository) {
        this.pedidoRepository = pedidoRepository;
        this.detalleRepository = detalleRepository;
        this.productoRepository = productoRepository;
        this.movimientoRepository = movimientoRepository;
        this.contableRepository = contableRepository;
    }

    @Transactional
    public Pedido registrarVenta(Pedido pedido, Detalle_pedido detalle){
        
        Producto producto = productoRepository.findById(detalle.getIdProductos().getIdProductos())
                .orElseThrow(() -> new RuntimeException("El producto no existe"));
        
        if(producto.getStockDisponible() < detalle.getUnidades()){
            throw new RuntimeException("Stock insuficiente para: " + producto.getNombrePeluche());
        }

        producto.setStockDisponible(producto.getStockDisponible() - detalle.getUnidades());
        productoRepository.save(producto);  

        BigDecimal totalVenta = producto.getPrecio()
                .multiply(BigDecimal.valueOf(detalle.getUnidades()));

        pedido.setTotal(totalVenta);
        Pedido pedidoGuardado = pedidoRepository.save(pedido);

        detalle.setIdPedidos(pedidoGuardado);
        detalle.setIdProductos(producto);
        detalle.setPrecioUnidad(producto.getPrecio());
        detalleRepository.save(detalle);

        Movimiento_inventario movimiento = new Movimiento_inventario();

        movimiento.setProducto(producto);
        movimiento.setFecha(LocalDateTime.now());
        movimiento.setCantidad(detalle.getUnidades());
        movimiento.setMotivo("VENTA");
        
        movimientoRepository.save(movimiento);

        Registro_contable registro = new Registro_contable();

        registro.setIdPedido(pedidoGuardado);
        registro.setFecha(LocalDateTime.now());
        registro.setMonto(totalVenta);
        registro.setConcepto("Venta de " + producto.getNombrePeluche());
        registro.setTipoMovimiento("INGRESO");

        contableRepository.save(registro);

        return pedidoGuardado;
    }
}
