package com.proyectofinal.alfredogarcia.carrito_compra.service.producto;

import com.proyectofinal.alfredogarcia.carrito_compra.entity.Producto;
import java.util.List;

/**
 * Define las operaciones de negocio relacionadas con productos.
 */
public interface ProductoService {

    List<Producto> listarProductos();

    Producto obtenerPorId(Long idProducto);

    Producto guardarProducto(Producto producto);

    Producto actualizarProducto(Long idProducto, Producto producto);

    void eliminarProducto(Long idProducto);
}

