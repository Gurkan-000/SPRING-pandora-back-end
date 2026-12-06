package com.example.pandora_back_end.repositories;

import com.example.pandora_back_end.entities.Categoria;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class CategoriaRepository {

    private final List<Categoria> categorias = new ArrayList<>();

    public CategoriaRepository() {
        categorias.add(Categoria.builder()
                .id(UUID.randomUUID())
                .nombre("Tecnología")
                .build());

        categorias.add(Categoria.builder()
                .id(UUID.randomUUID())
                .nombre("Accesorios")
                .build());

        categorias.add(Categoria.builder()
                .id(UUID.randomUUID())
                .nombre("Hogar")
                .build());
    }

    public List<Categoria> findAll() {
        return categorias;
    }

    public Optional<Categoria> findById(UUID id) {
        return categorias.stream()
                .filter(categoria -> categoria.getId().equals(id))
                .findFirst();
    }

    public Categoria save(Categoria categoria) {
        categorias.add(categoria);
        return categoria;
    }

    public void delete(Categoria categoria) {
        categorias.remove(categoria);
    }
}