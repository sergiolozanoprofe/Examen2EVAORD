package es.iesquevedo.dao;

import es.iesquevedo.modelo.Venta;
import es.iesquevedo.util.GsonFactory;

import java.io.IOException;
import java.nio.file.Files;
import java.util.List;
import java.util.Optional;

public interface VentaRepositoryInterface {
    default void cargarDatos() {

    }

    default void guardarDatos() {

    }

    List<Venta> obtenerTodas();

    Optional<Venta> buscarPorNumero(String numeroVenta);

    boolean insertar(Venta nuevaVenta);

    boolean eliminarPorNumero(String numeroVenta);
}
