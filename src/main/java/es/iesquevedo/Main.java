package es.iesquevedo;

import es.iesquevedo.dao.*;
import es.iesquevedo.service.*;
import es.iesquevedo.ui.ControladorConsola;
import org.jboss.weld.environment.se.Weld;
import org.jboss.weld.environment.se.WeldContainer;

import java.util.Scanner;

public class Main {
   /* private static final Scanner entrada = new Scanner(System.in);
    private static final ClienteRepository clienteRepository = new ClienteRepositoryImpl();
    private static final VentaRepository ventaRepository = new VentaRepositoryImpl();
    private static final VideojuegoRepository videojuegoRepository = new VideojuegoRepositoryImpl();

    private static final VideojuegoService servicioVideoJuego = new VideojuegoServiceImpl(videojuegoRepository);
    private static final ClienteService servicioClientes = new ClienteServiceImpl(clienteRepository);
    private static final VentaService servicioVentas = new VentaServiceImpl(ventaRepository,videojuegoRepository,clienteRepository);
    private static final ControladorConsola controlador = new ControladorConsola(entrada,servicioVideoJuego,servicioClientes,servicioVentas);
*/

    public static void main(String[] args) {

       try( WeldContainer container = new Weld().initialize();) {
           ControladorConsola controlador = container.select(ControladorConsola.class).get();

           try (Scanner entrada = new Scanner(System.in)) {
               boolean ejecutando = true;
               while (ejecutando) {
                   System.out.println("\n=== Tienda de Videojuegos ===");
                   System.out.println("1) Gestión de Videojuegos");
                   System.out.println("2) Gestión de Clientes");
                   System.out.println("3) Gestión de Ventas");
                   System.out.println("0) Salir");
                   System.out.print("Seleccione opción: ");
                   String opcion = entrada.nextLine().trim();
                   switch (opcion) {
                       case "1" -> controlador.menuVideojuegos();
                       case "2" -> controlador.menuClientes();
                       case "3" -> controlador.menuVentas();
                       case "0" -> ejecutando = false;
                       default -> System.out.println("Opción no válida");
                   }
               }
               System.out.println("Hasta pronto!");
           }
       }
    }
}



