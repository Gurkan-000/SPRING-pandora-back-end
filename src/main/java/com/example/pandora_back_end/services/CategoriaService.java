package com.example.pandora_back_end.services;

import com.example.pandora_back_end.entities.Categoria;
import com.example.pandora_back_end.repositories.CategoriaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public List<Categoria> listar() {
        return categoriaRepository.findAll();
    }

    public Categoria buscarPorId(UUID id) {
        return categoriaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada"));
    }

    public Categoria crear(Categoria categoria) {
        categoria.setId(UUID.randomUUID());
        return categoriaRepository.save(categoria);
    }

    public Categoria actualizar(UUID id, Categoria categoriaActualizada) {
        Categoria categoria = buscarPorId(id);
        categoria.setNombre(categoriaActualizada.getNombre());
        return categoria;
    }

    public void eliminar(UUID id) {
        Categoria categoria = buscarPorId(id);
        categoriaRepository.delete(categoria);
    }
}