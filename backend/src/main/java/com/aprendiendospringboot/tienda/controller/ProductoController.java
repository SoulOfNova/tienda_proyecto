package com.aprendiendospringboot.tienda.controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.UUID;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.aprendiendospringboot.tienda.model.Producto;
import com.aprendiendospringboot.tienda.repository.ProductoRepository;
import com.aprendiendospringboot.tienda.service.ProductoService;

@RestController
@RequestMapping("/api/productos")
@CrossOrigin(origins = "http://localhost:4200")
public class ProductoController {

    private final ProductoRepository productoRepository;
    private final ProductoService productoService;

    public ProductoController(ProductoRepository productoRepository, ProductoService productoService) {
    this.productoRepository = productoRepository;
    this.productoService = productoService;
}

    @GetMapping
    public List<Producto> listarProductos() {
        return productoRepository.findAll();
    }

    @PostMapping
    public Producto crearProducto(@RequestBody Producto producto) {
        return productoRepository.save(producto);
    }

    @DeleteMapping("/{id}")
    public void eliminarProducto(@PathVariable Integer id) {
        productoRepository.deleteById(id);
    }

    @PostMapping("/{id}/entrada")
    public Producto registrarEntrada(
        @PathVariable Integer id,
        @RequestParam Integer cantidad,
        @RequestParam(defaultValue = "INGRESO") String motivo) {
        return productoService.registrarEntrada(id, cantidad, motivo);
    }

    @PutMapping("/{id}")
    public Producto actualizarProducto(@PathVariable Integer id, @RequestBody Producto productoActualizado) {
        return productoRepository.findById(id).map(producto -> {
            producto.setNombrePeluche(productoActualizado.getNombrePeluche());
            producto.setPrecio(productoActualizado.getPrecio());
            producto.setStockDisponible(productoActualizado.getStockDisponible());
            producto.setCategoria(productoActualizado.getCategoria());
            producto.setLargo(productoActualizado.getLargo());
            producto.setAncho(productoActualizado.getAncho());
            return productoRepository.save(producto);
        }).orElse(null);
    }

    @PostMapping("/{id}/imagen")
    public Producto subirImagen(
            @PathVariable Integer id,
            @RequestParam("archivo") MultipartFile archivo) throws IOException {

        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        Path carpeta = Paths.get("uploads");
        if (!Files.exists(carpeta)) {
            Files.createDirectories(carpeta);
        }

        String nombreArchivo = UUID.randomUUID() + "_" + archivo.getOriginalFilename();
        Path rutaArchivo = carpeta.resolve(nombreArchivo);

        Files.copy(archivo.getInputStream(), rutaArchivo, StandardCopyOption.REPLACE_EXISTING);

        producto.setImagenUrl("/uploads/" + nombreArchivo);
        return productoRepository.save(producto);
    }
}