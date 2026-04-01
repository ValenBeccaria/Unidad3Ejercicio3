package com.programacion4.unidad3ej3.feature.producto.services.impl.domain;

import com.programacion4.unidad3ej3.config.exceptions.ConflictException;
import org.springframework.stereotype.Service;
import com.programacion4.unidad3ej3.feature.producto.services.interfaces.domain.IProductoCreateService;
import com.programacion4.unidad3ej3.feature.producto.dtos.request.ProductoCreateRequestDto;
import com.programacion4.unidad3ej3.feature.producto.dtos.response.ProductoResponseDto;
import com.programacion4.unidad3ej3.feature.producto.models.Producto;
import com.programacion4.unidad3ej3.feature.producto.repositories.IProductoRepository;
import com.programacion4.unidad3ej3.feature.producto.mappers.ProductoMapper;
import com.programacion4.unidad3ej3.feature.producto.services.interfaces.commons.IProductoExistByNameService;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ProductoCreateService implements IProductoCreateService {

    private final IProductoExistByNameService productoExistByNameService;
    private final IProductoRepository productoRepository;

    @Override
    public ProductoResponseDto create(ProductoCreateRequestDto dto) {
        // Validar si el nombre del producto ya existe
        if (productoExistByNameService.existByName(ProductoMapper.capitalize(dto.getNombre()))) {
            throw new ConflictException("El nombre del producto ya existe");
        }

        // Mapear DTO a entidad y aplicar transformaciones
        Producto productoAGuardar = ProductoMapper.toEntity(dto);
        
        // Guardar en base de datos
        Producto productoGuardado = productoRepository.save(productoAGuardar);

        // Retornar respuesta
        return ProductoMapper.toResponseDto(productoGuardado);
    }
}