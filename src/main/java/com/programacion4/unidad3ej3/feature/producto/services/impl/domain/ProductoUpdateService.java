package com.programacion4.unidad3ej3.feature.producto.services.impl.domain;

import com.programacion4.unidad3ej3.config.exceptions.ResourceNotFoundException;
import com.programacion4.unidad3ej3.feature.producto.dtos.request.ProductoUpdateRequestDto;
import com.programacion4.unidad3ej3.feature.producto.dtos.response.ProductoResponseDto;
import com.programacion4.unidad3ej3.feature.producto.mappers.ProductoMapper;
import com.programacion4.unidad3ej3.feature.producto.models.Producto;
import com.programacion4.unidad3ej3.feature.producto.repositories.IProductoRepository;
import com.programacion4.unidad3ej3.feature.producto.services.interfaces.domain.IProductoUpdateService;
import org.springframework.stereotype.Service;

@Service
public class ProductoUpdateService implements IProductoUpdateService {

    private final IProductoRepository repository;

    public ProductoUpdateService(IProductoRepository repository) {
        this.repository = repository;
    }

    @Override
    public ProductoResponseDto actualizar(Long id, ProductoUpdateRequestDto dto) {
        // Buscar producto
        Producto producto = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto con ID " + id + " no encontrado"));

        // Actualizar campos con capitalización
        producto.setNombre(ProductoMapper.capitalize(dto.getNombre()));
        producto.setDescripcion(ProductoMapper.capitalize(dto.getDescripcion()));
        producto.setCodigo(dto.getCodigo());
        producto.setPrecio(dto.getPrecio());
        producto.setStock(dto.getStock());

        // Guardar cambios
        Producto actualizado = repository.save(producto);

        // Convertir a DTO de respuesta
        return ProductoMapper.toResponseDto(actualizado);
    }
}
