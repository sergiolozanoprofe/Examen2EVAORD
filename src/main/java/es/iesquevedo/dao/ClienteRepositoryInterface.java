package es.iesquevedo.dao;

import es.iesquevedo.modelo.Cliente;
import es.iesquevedo.util.GsonFactory;

import java.io.IOException;
import java.nio.file.Files;
import java.util.List;
import java.util.Optional;

public interface ClienteRepositoryInterface {
    default void cargarDatos() {
        try {
            if (Files.notExists(archivoClientes.getParent())) {
                Files.createDirectories(archivoClientes.getParent());
            }
            if (Files.notExists(archivoClientes)) {
                Files.writeString(archivoClientes, "[]");
            }
            String contenidoJson = Files.readString(archivoClientes);
            List<Cliente> listaCargada = GsonFactory.getGson().fromJson(contenidoJson, tipoLista);
            if (listaCargada != null) {
                clientes = listaCargada;
            }
        } catch (IOException error) {
            System.err.println("Error al cargar clientes: " + error.getMessage());
        }
    }

    default void guardarDatos() {
        try {
            String jsonClientes = GsonFactory.getGson().toJson(clientes, tipoLista);
            Files.writeString(archivoClientes, jsonClientes);
        } catch (IOException error) {
            System.err.println("Error al guardar clientes: " + error.getMessage());
        }
    }

    List<Cliente> obtenerTodos();

    Optional<Cliente> buscarPorCodigo(String codigo);

    boolean insertar(Cliente nuevoCliente);

    boolean eliminarPorCodigo(String codigo);
}
