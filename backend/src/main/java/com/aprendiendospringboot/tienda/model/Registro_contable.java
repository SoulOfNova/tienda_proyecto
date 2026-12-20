package com.aprendiendospringboot.tienda.model;

import java.math.BigDecimal;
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

1.......(25)Clase Producto
2.......(30)Conexiones con Tabla SQL
3.......(51)Constructor Vacio obligatorio para JPA
4.......(55)Constructor con parametros
5.......(66)Getters y Setters

*/

/*<-- Clase Producto -->*/
@Entity
@Table(name = "registros_contables")
public class Registro_contable {

    /*<-- Conexiones con Tabla SQL -->*/
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_registros_contables", nullable = false)
    private Integer idRegistrosContables;

    @ManyToOne
    @JoinColumn(name = "id_pedido", nullable = true)
    private Pedido idPedido;

    @Column(name = "fecha", nullable = false)
    private LocalDateTime fecha;

    @Column(name = "monto", precision = 10, scale = 2, nullable = false)
    private BigDecimal monto;

    @Column(name = "concepto", length = 100, nullable = false)
    private String concepto;
    
    @Column(name = "tipo_movimiento", length = 100, nullable = false)
    private String tipoMovimiento;

    /*<-- Constructor Vacio obligatorio para JPA -->*/
    public Registro_contable(){
    }

    /*<-- Constructor con parametros -->*/
    public Registro_contable(Integer idRegistrosContables, Pedido idPedido, LocalDateTime fecha, BigDecimal monto,
            String concepto, String tipoMovimiento) {
        this.idRegistrosContables = idRegistrosContables;
        this.idPedido = idPedido;
        this.fecha = fecha;
        this.monto = monto;
        this.concepto = concepto;
        this.tipoMovimiento = tipoMovimiento;
    }

    /*<-- Getters y Setters -->*/
    public Integer getIdRegistrosContables() { return idRegistrosContables; }
    public void setIdRegistrosContables(Integer idRegistrosContables) { this.idRegistrosContables = idRegistrosContables; }

    public Pedido getIdPedido() { return idPedido; }
    public void setIdPedido(Pedido idPedido) { this.idPedido = idPedido; }

    public LocalDateTime getFecha() { return fecha; }
    public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }

    public BigDecimal getMonto() { return monto; }
    public void setMonto(BigDecimal monto) { this.monto = monto; }

    public String getConcepto() { return concepto; }
    public void setConcepto(String concepto) { this.concepto = concepto; }

    public String getTipoMovimiento() { return tipoMovimiento; }
    public void setTipoMovimiento(String tipoMovimiento) { this.tipoMovimiento = tipoMovimiento; }
    
}
