package com.aprendiendospringboot.tienda.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.aprendiendospringboot.tienda.model.Pedido;

@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Integer>{
}
