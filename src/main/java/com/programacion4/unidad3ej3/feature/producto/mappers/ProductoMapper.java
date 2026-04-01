package com.programacion4.unidad3ej3.feature.producto.mappers;

import com.programacion4.unidad3ej3.feature.producto.dtos.request.ProductoCreateRequestDto;
import com.programacion4.unidad3ej3.feature.producto.dtos.response.ProductoResponseDto;
import com.programacion4.unidad3ej3.feature.producto.models.Producto;

public class ProductoMapper {
    
    /**
     * Capitaliza un texto: primera letra mayúscula, resto minúsculas
     * Ejemplo: "remera DE ALGODÓN" → "Remera de algodón"
     */
    public static String capitalize(String text) {
        if (text == null || text.isEmpty()) {
            return text;
        }
        return text.substring(0, 1).toUpperCase() + text.substring(1).toLowerCase();
    }
    
    public static Producto toEntity(ProductoCreateRequestDto dto) {
        Producto producto = new Producto();
        // Aplicar capitalización a nombre y descripción
        producto.setNombre(capitalize(dto.getNombre()));
        producto.setCodigo(dto.getCodigo());
        producto.setDescripcion(capitalize(dto.getDescripcion()));
        producto.setPrecio(dto.getPrecio());
        producto.setStock(dto.getStock());
        // Inicializar estaEliminado en false (soft delete)
        producto.setEstaEliminado(false);
        return producto;
    }

    public static ProductoResponseDto toResponseDto(Producto producto) {
        ProductoResponseDto dto = new ProductoResponseDto();
        dto.setId(producto.getId());
        dto.setNombre(producto.getNombre());
        dto.setCodigo(producto.getCodigo());
        dto.setDescripcion(producto.getDescripcion());
        dto.setPrecio(producto.getPrecio());
        dto.setStock(producto.getStock());
        return dto;
    }
}
