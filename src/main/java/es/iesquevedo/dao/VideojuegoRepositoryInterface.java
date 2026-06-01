package es.iesquevedo.dao;

import es.iesquevedo.modelo.Videojuego;
import es.iesquevedo.util.GsonFactory;

import java.io.IOException;
import java.nio.file.Files;
import java.util.List;
import java.util.Optional;

public interface VideojuegoRepositoryInterface {
    default void cargarDatos() {

    }

    default void guardarDatos() {

    }

    List<Videojuego> obtenerTodos();

    Optional<Videojuego> buscarPorCodigo(String codigo);

    boolean insertar(Videojuego nuevoVideojuego);

    boolean eliminarPorCodigo(String codigo);

    void modificar(Videojuego videojuegoModificado);
}
