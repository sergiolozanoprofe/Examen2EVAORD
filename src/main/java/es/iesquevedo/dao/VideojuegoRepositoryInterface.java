package es.iesquevedo.dao;

import es.iesquevedo.modelo.Videojuego;
import es.iesquevedo.util.GsonFactory;

import java.io.IOException;
import java.nio.file.Files;
import java.util.List;
import java.util.Optional;

public interface VideojuegoRepositoryInterface {
    default void cargarDatos() {
        try {
            if (Files.notExists(archivoVideojuegos.getParent())) {
                Files.createDirectories(archivoVideojuegos.getParent());
            }
            if (Files.notExists(archivoVideojuegos)) {
                Files.writeString(archivoVideojuegos, "[]");
            }
            String contenidoJson = Files.readString(archivoVideojuegos);
            List<Videojuego> listaCargada = GsonFactory.getGson().fromJson(contenidoJson, tipoLista);
            if (listaCargada != null) {
                videojuegos = listaCargada;
            }
        } catch (IOException error) {
            System.err.println("Error al cargar videojuegos: " + error.getMessage());
        }
    }

    default void guardarDatos() {
        try {
            String jsonVideojuegos = GsonFactory.getGson().toJson(videojuegos, tipoLista);
            Files.writeString(archivoVideojuegos, jsonVideojuegos);
        } catch (IOException error) {
            System.err.println("Error al guardar videojuegos: " + error.getMessage());
        }
    }

    List<Videojuego> obtenerTodos();

    Optional<Videojuego> buscarPorCodigo(String codigo);

    boolean insertar(Videojuego nuevoVideojuego);

    boolean eliminarPorCodigo(String codigo);

    void modificar(Videojuego videojuegoModificado);
}
