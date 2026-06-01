package es.iesquevedo.service;

import es.iesquevedo.dao.VideojuegoRepositoryImpl;
import es.iesquevedo.modelo.Videojuego;
import es.iesquevedo.dao.VideojuegoRepository;

import java.util.List;
import java.util.Optional;

public class VideojuegoService {
    private final VideojuegoRepository repositorio;

    public VideojuegoService() {
        this.repositorio = new VideojuegoRepositoryImpl();
    }

    public List<Videojuego> obtenerTodos() {
        return repositorio.obtenerTodos();
    }

    public Optional<Videojuego> buscarPorCodigo(String codigo) {
        return repositorio.buscarPorCodigo(codigo);
    }

    public boolean agregarVideojuego(Videojuego videojuego) {
        if (videojuego.getCodigo() == null || videojuego.getCodigo().isBlank()) {
            return false;
        }
        if (videojuego.getTitulo() == null || videojuego.getTitulo().isBlank()) {
            return false;
        }
        if (videojuego.getPrecioUnitario() <= 0) {
            return false;
        }
        return repositorio.insertar(videojuego);
    }

    public boolean eliminarVideojuego(String codigo) {
        return repositorio.eliminarPorCodigo(codigo);
    }

    public void actualizarVideojuego(Videojuego videojuego) {
        repositorio.modificar(videojuego);
    }
}
