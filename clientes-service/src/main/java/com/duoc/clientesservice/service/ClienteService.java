package com.duoc.clientesservice.service;
import com.duoc.clientesservice.dto.ClienteRequest;
import com.duoc.clientesservice.dto.ClienteResponse;
import com.duoc.clientesservice.exception.ClienteException;
import com.duoc.clientesservice.model.Cliente;
import com.duoc.clientesservice.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ClienteService {
    private final ClienteRepository repository;
    public List<Cliente> listar(){
        return repository.findAll();
    }
    public ClienteResponse guardar(ClienteRequest request){
        if(repository.existsByEmail(request.getEmail())){
            throw new ClienteException("El cliente ya existe");
        }
        Cliente cliente = Cliente.builder()
                .nombre(request.getNombre())
                .apellido(request.getApellido())
                .email(request.getEmail())
                .telefono(request.getTelefono())
                .build();
        Cliente guardado = repository.save(cliente);

        return ClienteResponse.builder()
                .id(guardado.getId())
                .nombre(guardado.getNombre())
                .apellido(guardado.getApellido())
                .email(guardado.getEmail())
                .telefono(guardado.getTelefono())
                .build();
    }
    public void eliminar(Long id){

        Cliente cliente = repository.findById(id)
                .orElseThrow(() ->
                        new ClienteException("Cliente no encontrado"));
        repository.delete(cliente);
    }
}