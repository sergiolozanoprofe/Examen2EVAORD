package es.iesquevedo.dao;

import es.iesquevedo.modelo.Venta;
import es.iesquevedo.util.GsonFactory;

import java.io.IOException;
import java.nio.file.Files;
import java.util.List;
import java.util.Optional;

public interface VentaRepositoryInterface {
    default void cargarDatos() {
        try {
            if (Files.notExists(archivoVentas.getParent())) {
                Files.createDirectories(archivoVentas.getParent());
            }
            if (Files.notExists(archivoVentas)) {
                Files.writeString(archivoVentas, "[]");
            }
            String contenidoJson = Files.readString(archivoVentas);
            List<Venta> listaCargada = GsonFactory.getGson().fromJson(contenidoJson, tipoLista);
            if (listaCargada != null) {
                ventas = listaCargada;
            }
        } catch (IOException error) {
            System.err.println("Error al cargar ventas: " + error.getMessage());
        }
    }

    default void guardarDatos() {
        try {
            String jsonVentas = GsonFactory.getGson().toJson(ventas, tipoLista);
            Files.writeString(archivoVentas, jsonVentas);
        } catch (IOException error) {
            System.err.println("Error al guardar ventas: " + error.getMessage());
        }
    }

    List<Venta> obtenerTodas();

    Optional<Venta> buscarPorNumero(String numeroVenta);

    boolean insertar(Venta nuevaVenta);

    boolean eliminarPorNumero(String numeroVenta);
}
