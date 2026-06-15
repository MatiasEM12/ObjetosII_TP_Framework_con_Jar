package Mellado.Main;



import framework.Accion;
import framework.CargadorAcciones;
import framework.FrameworkConsola;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        String rutaConfig = "src/main/resources/acciones.txt";;
        System.out.println("Cargando acciones : " + rutaConfig);
        CargadorAcciones cargador = new CargadorAcciones();
        List<Accion> acciones = cargador.cargarAcciones(rutaConfig);

        if (acciones.isEmpty()) {
            System.out.println("No se encontraron acciones para cargar.");
            return;
        }

        FrameworkConsola framework = new FrameworkConsola(acciones);
        framework.ejecutar();
    }
}