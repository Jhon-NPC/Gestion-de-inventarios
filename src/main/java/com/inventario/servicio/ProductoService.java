package com.inventario.servicio;

import com.inventario.modelo.Producto;
import com.inventario.persistencia.ProductoDAO;

import java.sql.SQLException;

public class ProductoService {

    private ProductoDAO productoDAO;

    public ProductoService(ProductoDAO productoDAO) {
        this.productoDAO = productoDAO;
    }

    public void registrarProducto(Producto producto) throws SQLException {
        if (producto.getNombre() == null || producto.getNombre().isEmpty()) {
            throw new IllegalArgumentException("El nombre del producto no puede estar vacío.");
        }
        if (producto.getCantidad() < 0 || producto.getPrecio() < 0) {
            throw new IllegalArgumentException("La cantidad y el precio deben ser positivos.");
        }

        productoDAO.create(producto);
    }

    public Producto obtenerProducto(int id) throws SQLException {
        return productoDAO.read(id);
    }

    public void actualizarProducto(Producto producto) throws SQLException {
        if (producto.getId() <= 0) {
            throw new IllegalArgumentException("ID del producto inválido.");
        }
        if (producto.getNombre() == null || producto.getNombre().isEmpty()) {
            throw new IllegalArgumentException("El nombre del producto no puede estar vacío.");
        }
        if (producto.getCantidad() < 0 || producto.getPrecio() < 0) {
            throw new IllegalArgumentException("La cantidad y el precio deben ser positivos.");
        }

        productoDAO.update(producto);
    }

    public void eliminarProducto(int id) throws SQLException {
        if (id <= 0) {
            throw new IllegalArgumentException("ID del producto inválido.");
        }

        productoDAO.delete(id);
    }
}