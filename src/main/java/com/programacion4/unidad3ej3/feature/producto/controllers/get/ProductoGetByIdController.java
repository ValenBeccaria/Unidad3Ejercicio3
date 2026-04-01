package com.programacion4.unidad3ej3.feature.producto.controllers.get;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.programacion4.unidad3ej3.config.BaseResponse;
import com.programacion4.unidad3ej3.feature.producto.dtos.response.ProductoResponseDto;
import com.programacion4.unidad3ej3.feature.producto.services.interfaces.domain.IProductoGetByIdService;

@RestController
@RequestMapping("/productos")
public class ProductoGetByIdController {

    private final IProductoGetByIdService service;

    public ProductoGetByIdController(IProductoGetByIdService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public ResponseEntity<BaseResponse<ProductoResponseDto>> getById(@PathVariable Long id) {
        ProductoResponseDto producto = service.getById(id);
        
        return ResponseEntity.ok(BaseResponse.ok(
            producto,
            "Producto obtenido correctamente"
        ));
    }
}
