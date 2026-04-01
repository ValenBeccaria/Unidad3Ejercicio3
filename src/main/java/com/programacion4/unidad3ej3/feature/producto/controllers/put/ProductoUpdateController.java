package com.programacion4.unidad3ej3.feature.producto.controllers.put;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.programacion4.unidad3ej3.config.BaseResponse;
import com.programacion4.unidad3ej3.feature.producto.dtos.request.ProductoUpdateRequestDto;
import com.programacion4.unidad3ej3.feature.producto.dtos.response.ProductoResponseDto;
import com.programacion4.unidad3ej3.feature.producto.services.interfaces.domain.IProductoUpdateService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/productos")
public class ProductoUpdateController {

    private final IProductoUpdateService productoUpdateService;

    public ProductoUpdateController(IProductoUpdateService productoUpdateService) {
        this.productoUpdateService = productoUpdateService;
    }

    @PutMapping("/{id}")
    public ResponseEntity<BaseResponse<ProductoResponseDto>> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody ProductoUpdateRequestDto dto) {

        ProductoResponseDto actualizado = productoUpdateService.actualizar(id, dto);
        return ResponseEntity.ok(
            BaseResponse.ok(actualizado, "Producto actualizado correctamente")
        );
    }
}
