package com.programacion4.unidad3ej3.feature.producto.services.impl.domain;

import java.util.List;

import org.springframework.stereotype.Service;

import com.programacion4.unidad3ej3.feature.producto.dtos.response.ProductoResponseDto;
import com.programacion4.unidad3ej3.feature.producto.mappers.ProductoMapper;
import com.programacion4.unidad3ej3.feature.producto.models.Producto;
import com.programacion4.unidad3ej3.feature.producto.repositories.IProductoRepository;
import com.programacion4.unidad3ej3.feature.producto.services.interfaces.domain.IProductoListService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ProductoListService implements IProductoListService {

    private final IProductoRepository productoRepository;

    @Override
    public List<ProductoResponseDto> list() {
        // Obtener todos los productos de la base de datos
        // findAll() retorna Iterable, convertir a List
        List<Producto> productos = (List<Producto>) productoRepository.findAll();
        
        // Mapear cada Producto a ProductoResponseDto
        return productos.stream()
                .map(ProductoMapper::toResponseDto)
                .toList();
    }
}
