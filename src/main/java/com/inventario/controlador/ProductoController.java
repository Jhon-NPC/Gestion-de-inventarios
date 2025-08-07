package com.inventario.controlador;

import com.inventario.modelo.Producto;
import com.inventario.persistencia.ProductoDAO;
import com.inventario.servicio.ProductoService;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

@Path("/productos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Tag(name = "Producto", description = "Operaciones CRUD para productos")
public class ProductoController {

    private ProductoService productoService;

    public ProductoController() {
        try {
            Connection connection = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/inventario",
                "root",
                ""
            );
            ProductoDAO productoDAO = new ProductoDAO(connection);
            this.productoService = new ProductoService(productoDAO);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @POST
    @Operation(summary = "Registrar un nuevo producto",
        description = "Permite registrar un nuevo producto en el inventario")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Producto creado correctamente"),
        @ApiResponse(responseCode = "400", description = "Error al crear el producto", 
            content = @Content(mediaType = "application/json"))
    })
    public Response crearProducto(
        @Parameter(description = "Objeto producto a registrar", required = true)
        Producto producto) {
        try {
            productoService.registrarProducto(producto);
            return Response.status(Response.Status.CREATED).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST).entity(e.getMessage()).build();
        }
    }

    @GET
    @Path("/{id}")
    @Operation(summary = "Obtener un producto por ID",
        description = "Recupera un producto utilizando su ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Producto encontrado", 
            content = @Content(schema = @Schema(implementation = Producto.class))),
        @ApiResponse(responseCode = "404", description = "Producto no encontrado")
    })
    public Response obtenerProducto(
        @Parameter(description = "ID del producto a obtener", required = true)
        @PathParam("id") int id) {
        try {
            Producto producto = productoService.obtenerProducto(id);
            if (producto == null) {
                return Response.status(Response.Status.NOT_FOUND).build();
            }
            return Response.ok(producto).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity(e.getMessage()).build();
        }
    }

    @PUT
    @Operation(summary = "Actualizar un producto existente",
        description = "Permite actualizar los datos de un producto registrado")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Producto actualizado correctamente"),
        @ApiResponse(responseCode = "400", description = "Error al actualizar producto", 
            content = @Content(mediaType = "application/json"))
    })
    public Response actualizarProducto(
        @Parameter(description = "Producto con datos actualizados", required = true)
        Producto producto) {
        try {
            productoService.actualizarProducto(producto);
            return Response.ok().build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST).entity(e.getMessage()).build();
        }
    }

    @DELETE
    @Path("/{id}")
    @Operation(summary = "Eliminar un producto por ID",
        description = "Elimina un producto existente usando su ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Producto eliminado correctamente"),
        @ApiResponse(responseCode = "400", description = "Error al eliminar el producto")
    })
    public Response eliminarProducto(
        @Parameter(description = "ID del producto a eliminar", required = true)
        @PathParam("id") int id) {
        try {
            productoService.eliminarProducto(id);
            return Response.ok().build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST).entity(e.getMessage()).build();
        }
    }
}