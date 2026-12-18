package com.aprendiendospringboot.tienda.model;

import java.time.LocalDateTime;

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

1.......(28)Clase Producto
2.......(46)Conexiones con Tabla SQL
3.......(50)Constructor Vacio obligatorio para JPA
4.......(53)Constructor con parametros
5.......(60)Getters y Setters

*/

@Entity
@Table(name = "movimiento_inventario")
public class Movimiento_inventario {

    /*<-- Clase Producto -->*/
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_movimiento_inventario", nullable = false)
    private Integer idMoviminetoInventario;

    @ManyToOne
    @JoinColumn(name = "id_productos", nullable = true)
    private Producto producto;

    @Column(name = "fecha", nullable = false)
    private LocalDateTime fecha;

    @Column(name = "cantidad", nullable = false)
    private Integer cantidad;

    @Column(name = "motivo", length = 150, nullable = false)
    private String motivo;

    /*<-- Conexiones con Tabla SQL -->*/
    public Movimiento_inventario(){
    }

    /*<-- Constructor Vacio obligatorio para JPA -->*/
    public Movimiento_inventario(Integer idMoviminetoInventario, Producto producto, LocalDateTime fecha,
            Integer cantidad, String motivo) {
        this.idMoviminetoInventario = idMoviminetoInventario;
        this.producto = producto;
        this.fecha = fecha;
        this.cantidad = cantidad;
        this.motivo = motivo;
    }

    /*<-- Getters y Setters -->*/
    public Integer getIdMoviminetoInventario() { return idMoviminetoInventario; }
    public void setIdMoviminetoInventario(Integer idMoviminetoInventario) { this.idMoviminetoInventario = idMoviminetoInventario; }

    public Producto getProducto() { return producto; }
    public void setProducto(Producto producto) { this.producto = producto; }

    public LocalDateTime getFecha() { return fecha; }
    public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }

    public Integer getCantidad() { return cantidad; }
    public void setCantidad(Integer cantidad) { this.cantidad = cantidad; }

    public String getMotivo() { return motivo; }
    public void setMotivo(String motivo) { this.motivo = motivo; }
}
