package com.programacion4.unidad3ej3.feature.producto.services.impl.domain;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.programacion4.unidad3ej3.config.exceptions.ResourceNotFoundException;
import com.programacion4.unidad3ej3.feature.producto.models.Producto;
import com.programacion4.unidad3ej3.feature.producto.repositories.IProductoRepository;
import com.programacion4.unidad3ej3.feature.producto.services.interfaces.domain.IProductoDeleteService;

@Service
public class ProductoDeleteService implements IProductoDeleteService {

    @Autowired
    private IProductoRepository repository;

    @Override
    public void delete(Long id) {
        Producto producto = repository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Producto con ID " + id + " no encontrado"));

        // Soft Delete: solo marcar como eliminado
        producto.setEstaEliminado(true);
        repository.save(producto);
    }
}
