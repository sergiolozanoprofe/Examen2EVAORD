package es.iesquevedo.dao;

import es.iesquevedo.modelo.Cliente;
import es.iesquevedo.util.GsonFactory;

import java.io.IOException;
import java.nio.file.Files;
import java.util.List;
import java.util.Optional;

public interface ClienteRepositoryInterface {
    default void cargarDatos() {

    }

    default void guardarDatos() {

    }

    List<Cliente> obtenerTodos();

    Optional<Cliente> buscarPorCodigo(String codigo);

    boolean insertar(Cliente nuevoCliente);

    boolean eliminarPorCodigo(String codigo);
}
