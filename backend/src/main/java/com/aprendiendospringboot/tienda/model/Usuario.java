package com.aprendiendospringboot.tienda.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/*

INDICE DE CODIGO

1.......(20)Clase Usuario
2.......(26)Conexiones con Tabla SQL
3.......(44)Constructor Vacio obligatorio para JPA
4.......(47)Constructor con parametros
5.......(57)Getters y Setters

*/

/*<-- Clase Usuario -->*/

@Entity
@Table(name = "usuarios")
public class Usuario {
        
    /*<-- Conexiones con Tabla SQL -->*/

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_usuarios", nullable = false)
    private Integer idUsuarios;

    @Column(name = "nombre_completo", length = 100, nullable = false)
    private String nombreCompleto;

    @Column(name = "correo", length = 100, unique = true , nullable = false)
    private String correo;

    @Column(name = "contrasena", length = 255, nullable = false)
    private String contrasena;

    @Column(name = "rol", length = 30, nullable = false)
    private String rol;

    /*<-- Constructor Vacio obligatorio para JPA -->*/
    public Usuario(){
    }

    /*<-- Constructor con parametros --> */
    public Usuario(Integer idUsuarios, String nombreCompleto, String correo, String contrasena, String rol) {
        this.idUsuarios = idUsuarios;
        this.nombreCompleto = nombreCompleto;
        this.correo = correo;
        this.contrasena = contrasena;
        this.rol = rol;
    }

    /*<-- Getters y Setters --> */

    public Integer getIdUsuarios() { return idUsuarios; }
    public void setIdUsuarios(Integer idUsuarios) { this.idUsuarios = idUsuarios; }

    public String getNombreCompleto() { return nombreCompleto; }
    public void setNombreCompleto(String nombreCompleto) { this.nombreCompleto = nombreCompleto; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getContrasena() { return contrasena; }
    public void setContrasena(String contrasena) { this.contrasena = contrasena; }

    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }
    
}