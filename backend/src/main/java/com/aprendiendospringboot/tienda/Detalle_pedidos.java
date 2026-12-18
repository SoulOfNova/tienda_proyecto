package com.aprendiendospringboot.tienda;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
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
public class Detalle_pedidos {

    /*<-- Conexiones con Tabla SQL -->*/
    @Id
    @Column(name = "id_detalle_pedidos", nullable = false)
    private Integer idDetallePedidos;

    @ManyToOne
    @JoinColumn(name = "id_pedidos", nullable = true)
    private Pedidos idPedidos;
    
    @ManyToOne
    @JoinColumn(name = "id_productos", nullable = true)
    private Pedidos idProductos;

    @Column(name = "unidades", nullable = false)
    private Integer Unidades;

    @Column(name = "precio_unidad", precision = 10, scale = 2, nullable = false)
    private BigDecimal precioUnidad;

    /*<-- Constructor Vacio obligatorio para JPA -->*/
    public Detalle_pedidos(){
    }

    /*<-- Constructor con parametros -->*/
    public Detalle_pedidos(Integer idDetallePedidos, Pedidos idPedidos, Pedidos idProductos, Integer unidades,
            BigDecimal precioUnidad) {
        this.idDetallePedidos = idDetallePedidos;
        this.idPedidos = idPedidos;
        this.idProductos = idProductos;
        Unidades = unidades;
        this.precioUnidad = precioUnidad;
    }

    /*<-- Getters y Setters -->*/
    public Integer getIdDetallePedidos() { return idDetallePedidos; }
    public void setIdDetallePedidos(Integer idDetallePedidos) { this.idDetallePedidos = idDetallePedidos; }

    public Pedidos getIdPedidos() { return idPedidos; }
    public void setIdPedidos(Pedidos idPedidos) { this.idPedidos = idPedidos; }

    public Pedidos getIdProductos() { return idProductos; }
    public void setIdProductos(Pedidos idProductos) { this.idProductos = idProductos; }

    public Integer getUnidades() { return Unidades; }
    public void setUnidades(Integer unidades) { Unidades = unidades; }

    public BigDecimal getPrecioUnidad() { return precioUnidad; }
    public void setPrecioUnidad(BigDecimal precioUnidad) { this.precioUnidad = precioUnidad; }
}
