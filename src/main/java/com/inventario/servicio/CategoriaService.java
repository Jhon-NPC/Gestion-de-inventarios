package com.inventario.servicio;

import com.inventario.modelo.Categoria;
import com.inventario.persistencia.CategoriaDAO;

import java.sql.SQLException;
import java.sql.ResultSet;

public class CategoriaService {

    private CategoriaDAO categoriaDAO;

    public CategoriaService(CategoriaDAO categoriaDAO) {
        this.categoriaDAO = categoriaDAO;
    }

    public void registrarCategoria(Categoria categoria) throws SQLException {
        if (categoria.getNombre() == null || categoria.getNombre().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la categoría no puede estar vacío.");
        }

        categoriaDAO.create(categoria);
    }

    public ResultSet listarCategoria() throws SQLException {
        return categoriaDAO.read();
    }

    public void modificarCategoria(Categoria categoria) throws SQLException {
        if (categoria.getId() <= 0) {
            throw new IllegalArgumentException("ID de la categoría inválido.");
        }
        if (categoria.getNombre() == null || categoria.getNombre().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la categoría no puede estar vacío.");
        }

        categoriaDAO.update(categoria);
    }

    public void eliminarCategoria(int id) throws SQLException {
        if (id <= 0) {
            throw new IllegalArgumentException("ID de la categoría inválido.");
        }

        categoriaDAO.delete(id);
    }
}