package es.iesquevedo.dao;

import es.iesquevedo.modelo.Videojuego;
import org.junit.jupiter.api.Test;

import java.util.Optional;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

public class VideojuegoRepositoryImpl {
    @Test
    public void buscarPorCodigoTest() {
        try {
            assertEquals("cero", buscarPorCodigo());
            fail("Hacer fallar el test si no se produce el error");
        } catch (Exception e) {
            System.out.println("El error se ha producido, el test es correcto");
        }
    }


    public String buscarPorCodigo() {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Ingrese el codigo del videojuego");
        int codigo = entrada.nextInt();
        String resultado = "";
        if (codigo == 0 ){
            resultado = "cero";
        }
        return resultado;
    }
}
