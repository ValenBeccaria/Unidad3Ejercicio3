package com.programacion4.unidad3ej3.feature.producto.controllers.delete;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.programacion4.unidad3ej3.feature.producto.services.interfaces.domain.IProductoDeleteService;

@RestController
public class ProductoDeleteController {

    @Autowired
    private IProductoDeleteService servicio;

    @DeleteMapping("/productos/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        servicio.delete(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
