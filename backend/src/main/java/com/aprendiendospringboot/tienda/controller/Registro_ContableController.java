package com.aprendiendospringboot.tienda.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aprendiendospringboot.tienda.model.Registro_contable;
import com.aprendiendospringboot.tienda.repository.Registro_ContableRepository;

@RestController
@RequestMapping("/api/registros_contables")
@CrossOrigin(origins = "http://localhost:4200")
public class Registro_ContableController {

    private final Registro_ContableRepository registroRepository;

    public Registro_ContableController(Registro_ContableRepository registroRepository) {
        this.registroRepository = registroRepository;
    }

    @GetMapping
    public List<Registro_contable> listarRegistro_contable() {
        return registroRepository.findAll();
    }

    @PostMapping
    public Registro_contable crearRegistro_contable(@RequestBody Registro_contable registro_Contable) {
        return registroRepository.save(registro_Contable);
    }

    @DeleteMapping("/{id}")
    public void eliminarRegistro_contable(@PathVariable Integer id) {
        registroRepository.deleteById(id);
    }

    @PutMapping("/{id}")
    public Registro_contable actualizarRegistro_Contable(@PathVariable Integer id, @RequestBody Registro_contable registroActualizado) {
        return registroRepository.findById(id).map(registro_Contable -> {
            registro_Contable.setFecha(registroActualizado.getFecha());
            registro_Contable.setMonto(registroActualizado.getMonto());
            registro_Contable.setConcepto(registroActualizado.getConcepto());
            registro_Contable.setTipoMovimiento(registroActualizado.getTipoMovimiento());
            return registroRepository.save(registro_Contable);
        }).orElse(null);
    }
}