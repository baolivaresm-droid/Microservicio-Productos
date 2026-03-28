package com.example.Productos.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Productos.Model.Producto;
import com.example.Productos.Service.ProductoService;

@RestController
@RequestMapping("/api/v1/productos")
public class ProductoController {

    @Autowired
    private ProductoService productoService;

    @GetMapping
    public List<Producto> listar() {
        return productoService.getProductos();
    }

    @PostMapping
    public Producto crear(@RequestBody Producto producto) {
        return productoService.saveProducto(producto);
    }

    @GetMapping("/total")
public int obtenerTotalProductos() {
    return productoService.totalProductos();
    }

    @GetMapping("/{id}")
    public Producto buscar(@PathVariable int id) {
        return productoService.getProductoById(id);
    }

    @PutMapping("/{id}")
    public Producto actualizar(@PathVariable int id, @RequestBody Producto producto) {
        producto.setId(id);
        return productoService.updateProducto(producto);
    }

    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable int id) {
        return productoService.deleteProducto(id);
    }

}