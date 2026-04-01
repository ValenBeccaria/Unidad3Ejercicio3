package com.programacion4.unidad3ej3.feature.producto.controllers.post;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.programacion4.unidad3ej3.config.BaseResponse;
import com.programacion4.unidad3ej3.feature.producto.dtos.request.ProductoCreateRequestDto;
import com.programacion4.unidad3ej3.feature.producto.dtos.response.ProductoResponseDto;
import com.programacion4.unidad3ej3.feature.producto.services.interfaces.domain.IProductoCreateService;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/productos")
@AllArgsConstructor
public class ProductoCreateController {

    private final IProductoCreateService productoCreateService;

    @PostMapping
    public ResponseEntity<BaseResponse<ProductoResponseDto>> create(
        @Valid @RequestBody ProductoCreateRequestDto dto) {
        // Llamar al servicio para crear el producto
        ProductoResponseDto productoCreado = productoCreateService.create(dto);
        
        // Retornar 201 Created con el objeto creado
        return ResponseEntity.status(HttpStatus.CREATED).body(
            BaseResponse.ok(
                productoCreado,
                "Producto creado correctamente"
            )
        );
    }
}