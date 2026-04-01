package com.programacion4.unidad3ej3.feature.producto.services.interfaces.domain;

import java.util.List;

import com.programacion4.unidad3ej3.feature.producto.dtos.response.ProductoResponseDto;

public interface IProductoListService {
    
    /**
     * Obtiene la lista completa de productos registrados.
     * 
     * @return Lista de ProductoResponseDTO (vacía si no hay productos)
     */
    List<ProductoResponseDto> list();
}
