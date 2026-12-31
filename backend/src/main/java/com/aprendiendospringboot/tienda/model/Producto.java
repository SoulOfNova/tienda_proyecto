package com.aprendiendospringboot.tienda.model;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/*

INDICE DE CODIGO

1.......(21)Clase Producto
2.......(27)Conexiones con Tabla SQL
3.......(50)Constructor Vacio obligatorio para JPA
4.......(54)Constructor con parametros
5.......(65)Getters y Setters

*/

/*<-- Clase Producto -->*/
@Entity
@Table(name = "productos")
public class Producto {


    /*<-- Conexiones con Tabla SQL -->*/
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_productos", nullable = false)
    private Integer idProductos;

    @Column(name = "nombre_peluche", length = 100, nullable = false)
    private String nombrePeluche;

    @Column(name = "precio", precision = 10, scale = 2, nullable = false)
    private BigDecimal precio;

    @Column(name = "stock_disponible", nullable = false)
    private Integer stockDisponible;

    @Column(name = "categoria", length = 30, nullable = false)
    private String categoria;

    @Column(name = "largo", length = 30, nullable = false)
    private String largo;

    @Column(name = "ancho", length = 30, nullable = false)
    private String ancho;

    @Column(name = "imagen_url")
    private String imagenUrl;

    /*<-- Constructor Vacio obligatorio para JPA -->*/
    public Producto() {
    }

    /*<-- Constructor con parametros --> */
    public Producto(Integer idProductos, String nombrePeluche, BigDecimal precio, Integer stockDisponible,
        String categoria, String largo, String ancho, String imagenUrl) {
            this.idProductos = idProductos;
            this.nombrePeluche = nombrePeluche;
            this.precio = precio;
            this.stockDisponible = stockDisponible;
            this.categoria = categoria;
            this.largo = largo;
            this.ancho = ancho;
            this.imagenUrl = imagenUrl;
    }

    /*<-- Getters y Setters --> */
    public Integer getIdProductos() { return idProductos; }
    public void setIdProductos(Integer idProductos) { this.idProductos = idProductos; }

    public String getNombrePeluche() { return nombrePeluche; }
    public void setNombrePeluche(String nombrePeluche) { this.nombrePeluche = nombrePeluche; }

    public BigDecimal getPrecio() { return precio; }
    public void setPrecio(BigDecimal precio) { this.precio = precio; }

    public Integer getStockDisponible() { return stockDisponible; }
    public void setStockDisponible(Integer stockDisponible) { this.stockDisponible = stockDisponible; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public String getLargo() { return largo; }
    public void setLargo(String largo) { this.largo = largo; }

    public String getAncho() { return ancho; }
    public void setAncho(String ancho) { this.ancho = ancho; }

    public String getImagenUrl() { return imagenUrl; }
    public void setImagenUrl(String imagenUrl) { this.imagenUrl = imagenUrl; }
}
