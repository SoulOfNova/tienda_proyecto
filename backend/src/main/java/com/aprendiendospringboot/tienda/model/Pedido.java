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
@Table(name ="pedidos")
public class Pedido {

    /*<-- Conexiones con Tabla SQL -->*/
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_pedidos", nullable = false)
    private Integer idPedidos;

    @ManyToOne
    @JoinColumn(name = "id_usuarios", nullable = true)
    private Usuario idUsuarios;
    
    @Column(name = "metodo_pago", length = 30, nullable = false)
    private String metodoPago;

    @Column(name = "fecha", nullable = false)
    private LocalDateTime fecha;

    @Column(name = "estado_pago", length = 30, nullable = false)
    private String estadoPago;

    @Column(name = "total", precision = 10, scale = 2, nullable = false)
    private BigDecimal total;

    /*<-- Constructor Vacio obligatorio para JPA -->*/
    public Pedido(){
    }

    /*<-- Constructor con parametros -->*/
    public Pedido(Integer idPedidos, Usuario idUsuarios, String metodoPago, LocalDateTime fecha, String estadoPago,
            BigDecimal total) {
        this.idPedidos = idPedidos;
        this.idUsuarios = idUsuarios;
        this.metodoPago = metodoPago;
        this.fecha = fecha;
        this.estadoPago = estadoPago;
        this.total = total;
    }

    /*<-- Getters y Setters -->*/
    public Integer getIdPedidos() { return idPedidos; }
    public void setIdPedidos(Integer idPedidos) { this.idPedidos = idPedidos; }

    public Usuario getIdUsuarios() { return idUsuarios; }
    public void setIdUsuarios(Usuario idUsuarios) { this.idUsuarios = idUsuarios; }

    public String getMetodoPago() { return metodoPago; }
    public void setMetodoPago(String metodoPago) { this.metodoPago = metodoPago; }

    public LocalDateTime getFecha() { return fecha; }
    public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }

    public String getEstadoPago() { return estadoPago; }
    public void setEstadoPago(String estadoPago) { this.estadoPago = estadoPago; }

    public BigDecimal getTotal() { return total; }
    public void setTotal(BigDecimal total) { this.total = total; }
}
