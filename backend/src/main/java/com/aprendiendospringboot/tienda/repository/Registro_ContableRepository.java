package com.aprendiendospringboot.tienda.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.aprendiendospringboot.tienda.model.Registro_contable;

@Repository
public interface Registro_ContableRepository extends JpaRepository<Registro_contable, Integer>{
}