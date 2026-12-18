package com.aprendiendospringboot.tienda.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.aprendiendospringboot.tienda.model.Movimiento_inventario;

@Repository
public interface Movimiento_InventarioRepository extends JpaRepository<Movimiento_inventario, Integer>{

}
