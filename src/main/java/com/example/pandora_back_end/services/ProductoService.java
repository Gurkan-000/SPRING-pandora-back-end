package com.example.pandora_back_end.services;

import com.example.pandora_back_end.entities.Producto;
import com.example.pandora_back_end.repositories.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProductoService {

    private final ProductoRepository productoRepository;

    public List<Producto> listar() {
        return productoRepository.findAll();
    }

    public Producto buscarPorId(UUID id) {
        return productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));
    }

    public Producto crear(Producto producto) {
        producto.setId(UUID.randomUUID());
        return productoRepository.save(producto);
    }

    public Producto actualizar(UUID id, Producto productoActualizado) {
        Producto producto = buscarPorId(id);

        producto.setNombre(productoActualizado.getNombre());
        producto.setPrecio(productoActualizado.getPrecio());
        producto.setCategoria(productoActualizado.getCategoria());

        return producto;
    }

    public void eliminar(UUID id) {
        Producto producto = buscarPorId(id);
        productoRepository.delete(producto);
    }

}
