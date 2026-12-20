package com.aprendiendospringboot.tienda.model;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

/*

INDICE DE CODIGO

1.......(25)Clase Producto
2.......(30)Conexiones con Tabla SQL
3.......(49)Constructor Vacio obligatorio para JPA
4.......(53)Constructor con parametros
5.......(63)Getters y Setters

*/


/*<-- Clase Producto -->*/
@Entity
@Table(name = "detalle_pedidos")
public class Detalle_pedido {

    /*<-- Conexiones con Tabla SQL -->*/
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_detalle_pedidos", nullable = false)
    private Integer idDetallePedido;

    @ManyToOne
    @JoinColumn(name = "id_pedidos", nullable = true)
    private Pedido idPedidos;
    
    @ManyToOne
    @JoinColumn(name = "id_productos", nullable = true)
    private Producto idProductos;

    @Column(name = "unidades", nullable = false)
    private Integer unidades;

    @Column(name = "precio_unidad", precision = 10, scale = 2, nullable = false)
    private BigDecimal precioUnidad;

    /*<-- Constructor Vacio obligatorio para JPA -->*/
    public Detalle_pedido(){
    }

    /*<-- Constructor con parametros -->*/
    public Detalle_pedido(Integer idDetallePedido, Pedido idPedidos, Producto idProductos, Integer unidades,
            BigDecimal precioUnidad) {
        this.idDetallePedido = idDetallePedido;
        this.idPedidos = idPedidos;
        this.idProductos = idProductos;
        this.unidades = unidades;
        this.precioUnidad = precioUnidad;
    }

    /*<-- Getters y Setters -->*/
    public Integer getIdDetallePedidos() { return idDetallePedido; }
public void setIdDetallePedidos(Integer idDetallePedido) { this.idDetallePedido = idDetallePedido; }

    public Pedido getIdPedidos() { return idPedidos; }
    public void setIdPedidos(Pedido idPedidos) { this.idPedidos = idPedidos; }

    public Producto getIdProductos() { return idProductos; }
    public void setIdProductos(Producto idProductos) { this.idProductos = idProductos; }

    public Integer getUnidades() { return unidades; }
    public void setUnidades(Integer unidades) { this.unidades = unidades; }

    public BigDecimal getPrecioUnidad() { return precioUnidad; }
    public void setPrecioUnidad(BigDecimal precioUnidad) { this.precioUnidad = precioUnidad; }
}
