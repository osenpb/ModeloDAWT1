package com.practicat1.demo.service;


import com.practicat1.demo.model.Producto;
import com.practicat1.demo.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductoService {

    private final ProductoRepository productoRepository;

    public Producto guardarProducto(Producto producto) {
        return productoRepository.save(producto);
    }

    public List<Producto> obtenerProductos() {
        return productoRepository.findAll();
    }

    public boolean actualizarProducto(Producto producto){

        if(productoRepository.existsById(producto.getId())){
            productoRepository.save(producto);
            return true;
        }
        return false;
    }



}
