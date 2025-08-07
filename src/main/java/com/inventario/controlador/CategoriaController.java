package com.inventario.controlador;

import com.inventario.conexion.Conexion;
import com.inventario.modelo.Categoria;
import com.inventario.persistencia.CategoriaDAO;
import com.inventario.servicio.CategoriaService;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Path("/categorias")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Tag(name = "Categoría", description = "Operaciones CRUD para categorías")
public class CategoriaController {

    private CategoriaService categoriaService;

    public CategoriaController() {
        try {
            Connection connection = Conexion.getConnection();
            CategoriaDAO categoriaDAO = new CategoriaDAO(connection);
            this.categoriaService = new CategoriaService(categoriaDAO);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @POST
    @Operation(summary = "Crear nueva categoría")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Categoría creada exitosamente"),
        @ApiResponse(responseCode = "400", description = "Datos inválidos"),
        @ApiResponse(responseCode = "500", description = "Error del servidor")
    })
    public Response crearCategoria(Categoria categoria) {
        try {
            categoriaService.registrarCategoria(categoria);
            return Response.status(Response.Status.CREATED).entity("Categoría creada exitosamente").build();
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.BAD_REQUEST).entity(e.getMessage()).build();
        } catch (SQLException e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity("Error al crear categoría").build();
        }
    }

    @GET
    @Operation(summary = "Obtener todas las categorías")
    @ApiResponse(responseCode = "200", description = "Listado de categorías")
    public Response obtenerCategorias() {
        try {
            ResultSet rs = categoriaService.listarCategoria();
            List<Categoria> categorias = new ArrayList<>();
            while (rs.next()) {
                Categoria categoria = new Categoria(
                        rs.getInt("id"),
                        rs.getString("nombre")
                );
                categorias.add(categoria);
            }
            return Response.ok(categorias).build();
        } catch (SQLException e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity("Error al listar categorías").build();
        }
    }

    @PUT
    @Path("/{id}")
    @Operation(summary = "Actualizar una categoría existente")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Categoría actualizada correctamente"),
        @ApiResponse(responseCode = "400", description = "Datos inválidos"),
        @ApiResponse(responseCode = "500", description = "Error del servidor")
    })
    public Response actualizarCategoria(
        @Parameter(description = "ID de la categoría", required = true) @PathParam("id") int id,
        Categoria categoria
    ) {
        try {
            categoria.setId(id);
            categoriaService.modificarCategoria(categoria);
            return Response.ok("Categoría actualizada correctamente").build();
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.BAD_REQUEST).entity(e.getMessage()).build();
        } catch (SQLException e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity("Error al actualizar categoría").build();
        }
    }

    @DELETE
    @Path("/{id}")
    @Operation(summary = "Eliminar una categoría")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Categoría eliminada correctamente"),
        @ApiResponse(responseCode = "400", description = "ID inválido"),
        @ApiResponse(responseCode = "500", description = "Error del servidor")
    })
    public Response eliminarCategoria(
        @Parameter(description = "ID de la categoría", required = true) @PathParam("id") int id
    ) {
        try {
            categoriaService.eliminarCategoria(id);
            return Response.ok("Categoría eliminada correctamente").build();
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.BAD_REQUEST).entity(e.getMessage()).build();
        } catch (SQLException e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity("Error al eliminar categoría").build();
        }
    }
}