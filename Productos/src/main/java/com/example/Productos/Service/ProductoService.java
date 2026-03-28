package com.example.Productos.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Productos.Model.Producto;
import com.example.Productos.Repository.ProductoRepository;

@Service
public class ProductoService {
    @Autowired
    private ProductoRepository productoRepository;

    public List<Producto> getProductos() {
        return productoRepository.obtenerTodos();
    }

    public Producto saveProducto(Producto producto) {
        return productoRepository.guardar(producto);
    }

    public Producto getProductoById(int id) {
        return productoRepository.buscarPorId(id);
    }

    public Producto updateProducto(Producto producto) {
        return productoRepository.actualizar(producto);
    }

    public String deleteProducto(int id) {
        productoRepository.eliminar(id);
        return "Producto eliminado con éxito";
    }
    
    public int totalProductos() {
    return productoRepository.totalProductos();
}
}