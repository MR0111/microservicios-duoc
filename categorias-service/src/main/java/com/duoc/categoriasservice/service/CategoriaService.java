package com.duoc.categoriasservice.service;

import com.duoc.categoriasservice.dto.CategoriaRequest;
import com.duoc.categoriasservice.dto.CategoriaResponse;
import com.duoc.categoriasservice.exception.CategoriaException;
import com.duoc.categoriasservice.model.Categoria;
import com.duoc.categoriasservice.repository.CategoriaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoriaService {
    private final CategoriaRepository repository;
    public List<Categoria> listar(){
        return repository.findAll();
    }

    public CategoriaResponse guardar(CategoriaRequest request){
        Categoria categoria = new Categoria();
        categoria.setNombre(request.getNombre());
        categoria.setDescripcion(request.getDescripcion());
        Categoria guardada = repository.save(categoria);
        CategoriaResponse response = new CategoriaResponse();
        response.setId(guardada.getId());
        response.setNombre(guardada.getNombre());
        response.setDescripcion(guardada.getDescripcion());
        return response;
    }

    public void eliminar(Long id){
        Categoria categoria = repository.findById(id).orElse(null);
        if(categoria == null){
            throw new CategoriaException("Categoria no encontrada");
        }
        repository.delete(categoria);
    }
}