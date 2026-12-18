package com.aprendiendospringboot.tienda.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.aprendiendospringboot.tienda.model.Detalle_pedido;

@Repository
public interface Detalle_PedidoRepository extends JpaRepository<Detalle_pedido, Integer>{
}
