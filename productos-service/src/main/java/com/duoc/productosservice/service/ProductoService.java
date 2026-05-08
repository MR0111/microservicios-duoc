package com.duoc.productosservice.service;
import com.duoc.productosservice.dto.ProductoRequest;
import com.duoc.productosservice.dto.ProductoResponse;
import com.duoc.productosservice.exception.ProductoException;
import com.duoc.productosservice.model.Producto;
import com.duoc.productosservice.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductoService {

    private final ProductoRepository repository;

    public List<Producto> listarProductos() {
        log.info("Listando productos");
        return repository.findAll();
    }

    public ProductoResponse guardarProducto(ProductoRequest request) {

        if (repository.existsByNombre(request.getNombre())) {
            throw new ProductoException("El producto ya existe");
        }

        Producto producto = Producto.builder()
                .nombre(request.getNombre())
                .precio(request.getPrecio())
                .stock(request.getStock())
                .descripcion(request.getDescripcion())
                .build();

        Producto guardado = repository.save(producto);

        log.info("Producto guardado correctamente");

        return ProductoResponse.builder()
                .id(guardado.getId())
                .nombre(guardado.getNombre())
                .precio(guardado.getPrecio())
                .stock(guardado.getStock())
                .descripcion(guardado.getDescripcion())
                .build();
    }

    public void eliminarProducto(Long id) {

        Producto producto = repository.findById(id)
                .orElseThrow(() ->
                        new ProductoException("Producto no encontrado"));

        repository.delete(producto);

        log.info("Producto eliminado correctamente");
    }

    public ProductoResponse actualizarProducto(Long id, ProductoRequest request) {

        Producto producto = repository.findById(id)
                .orElseThrow(() ->
                        new ProductoException("Producto no encontrado"));

        producto.setNombre(request.getNombre());
        producto.setPrecio(request.getPrecio());
        producto.setStock(request.getStock());
        producto.setDescripcion(request.getDescripcion());

        Producto actualizado = repository.save(producto);

        log.info("Producto actualizado correctamente");

        return ProductoResponse.builder()
                .id(actualizado.getId())
                .nombre(actualizado.getNombre())
                .precio(actualizado.getPrecio())
                .stock(actualizado.getStock())
                .descripcion(actualizado.getDescripcion())
                .build();
    }

    public Producto obtenerProducto(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new ProductoException("Producto no encontrado"));
    }
}