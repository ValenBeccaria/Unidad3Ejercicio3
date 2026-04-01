package com.programacion4.unidad3ej3.feature.producto.controllers.get;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.programacion4.unidad3ej3.config.BaseResponse;
import com.programacion4.unidad3ej3.feature.producto.dtos.response.ProductoResponseDto;
import com.programacion4.unidad3ej3.feature.producto.services.interfaces.domain.IProductoListService;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/productos")
@AllArgsConstructor
public class ProductoListController {

    private final IProductoListService productoListService;

    @GetMapping
    public ResponseEntity<BaseResponse<List<ProductoResponseDto>>> list() {
        // Llamar al servicio para obtener la lista de productos
        List<ProductoResponseDto> productos = productoListService.list();
        
        // Retornar 200 OK con la lista (vacía o con datos)
        return ResponseEntity.status(HttpStatus.OK).body(
            BaseResponse.ok(
                productos,
                "Lista de productos obtenida correctamente"
            )
        );
    }
}
