package com.example.pandora_back_end.repositories;

import com.example.pandora_back_end.entities.Producto;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class ProductoRepository {

    private final List<Producto> productos = new ArrayList<>();

    public ProductoRepository() {
        productos.add(Producto.builder()
                .id(UUID.randomUUID())
                .nombre("Laptop")
                .categoria("Tecnología")
                .precio(2500.00)
                .build());

        productos.add(Producto.builder()
                .id(UUID.randomUUID())
                .nombre("Teclado")
                .categoria("Accesorios")
                .precio(120.00)
                .build());
    }

    public List<Producto> findAll() {
        return productos;
    }

    public Optional<Producto> findById(UUID id) {
        return productos.stream()
                .filter(producto -> producto.getId().equals(id))
                .findFirst();
    }

    public Producto save(Producto producto) {
        productos.add(producto);
        return producto;
    }

    public void delete(Producto producto) {
        productos.remove(producto);
    }
}