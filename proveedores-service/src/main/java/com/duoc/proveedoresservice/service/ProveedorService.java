package com.duoc.proveedoresservice.service;

import com.duoc.proveedoresservice.dto.ProveedorRequest;
import com.duoc.proveedoresservice.dto.ProveedorResponse;
import com.duoc.proveedoresservice.exception.ProveedorException;
import com.duoc.proveedoresservice.model.Proveedor;
import com.duoc.proveedoresservice.repository.ProveedorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProveedorService {

    private final ProveedorRepository repository;
    public List<Proveedor> listar(){
        return repository.findAll();
    }

    public ProveedorResponse guardar(ProveedorRequest request){

        Proveedor proveedor = new Proveedor();

        proveedor.setNombre(request.getNombre());
        proveedor.setEmpresa(request.getEmpresa());
        proveedor.setTelefono(request.getTelefono());
        proveedor.setEmail(request.getEmail());
        Proveedor guardado = repository.save(proveedor);
        ProveedorResponse response = new ProveedorResponse();
        response.setId(guardado.getId());
        response.setNombre(guardado.getNombre());
        response.setEmpresa(guardado.getEmpresa());
        response.setTelefono(guardado.getTelefono());
        response.setEmail(guardado.getEmail());
        return response;
    }

    public void eliminar(Long id){
        Proveedor proveedor = repository.findById(id).orElse(null);
        if(proveedor == null){
            throw new ProveedorException("Proveedor no encontrado");
        }

        repository.delete(proveedor);
    }
}