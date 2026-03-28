package com.example.Productos.Repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.example.Productos.Model.Producto;

@Repository
public class ProductoRepository {

    private List<Producto> listaProductos = new ArrayList<>();

    public ProductoRepository() {
        listaProductos.add(new Producto(1, "Arroz", "Tucapel", "L-001", LocalDate.of(2025, 12, 1), 1200));
        listaProductos.add(new Producto(2, "Aceite", "Chef", "L-045", LocalDate.of(2024, 8, 15), 2500));
    }

    public List<Producto> obtenerTodos() {
        return listaProductos;
    }

    public Producto buscarPorId(int id) {
        for (Producto producto : listaProductos) {
            if (producto.getId() == id) {
                return producto;
            }
        }
        return null;
    }

    public Producto guardar(Producto prod) {
        listaProductos.add(prod);
        return prod;
    }

    public Producto actualizar(Producto prod) {
        int id = 0;
        int idPosicion = 0;

        for (int i = 0; i < listaProductos.size(); i++) {
            if (listaProductos.get(i).getId() == prod.getId()) {
                id = prod.getId();
                idPosicion = i;
                break;
            }
        }

        Producto producto1 = new Producto();
        producto1.setId(id);
        producto1.setNombre(prod.getNombre());
        producto1.setMarca(prod.getMarca());
        producto1.setLote(prod.getLote());
        producto1.setFechaVencimiento(prod.getFechaVencimiento());
        producto1.setPrecio(prod.getPrecio());

        listaProductos.set(idPosicion, producto1);
        return producto1;
    }

    public void eliminar(int id) {
        listaProductos.removeIf(x -> x.getId() == id);
    }

    public int totalProductos() {
        return listaProductos.size();
    }
}