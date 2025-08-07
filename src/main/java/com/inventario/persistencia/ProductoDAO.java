package com.inventario.persistencia;

import com.inventario.modelo.Producto;
import java.sql.*;

public class ProductoDAO {

    private Connection connection;

    public ProductoDAO(Connection connection) {
        this.connection = connection;
    }

    public void create(Producto producto) throws SQLException {
        String sql = "INSERT INTO productos (nombre, cantidad, precio, categoriaId) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, producto.getNombre());
            ps.setInt(2, producto.getCantidad());
            ps.setDouble(3, producto.getPrecio());
            ps.setInt(4, producto.getCategoriaId());
            ps.executeUpdate();
        }
    }

    public Producto read(int id) throws SQLException {
        String sql = "SELECT * FROM productos WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Producto(rs.getInt("id"), rs.getString("nombre"), rs.getInt("cantidad"), rs.getDouble("precio"), rs.getInt("categoriaId"));
            }
            return null;
        }
    }

    public void update(Producto producto) throws SQLException {
        String sql = "UPDATE productos SET nombre = ?, cantidad = ?, precio = ?, categoriaId = ? WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, producto.getNombre());
            ps.setInt(2, producto.getCantidad());
            ps.setDouble(3, producto.getPrecio());
            ps.setInt(4, producto.getCategoriaId());
            ps.setInt(5, producto.getId());
            ps.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM productos WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}