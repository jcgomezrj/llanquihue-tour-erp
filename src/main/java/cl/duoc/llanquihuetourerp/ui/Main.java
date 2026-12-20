package cl.duoc.llanquihuetourerp.ui;

import cl.duoc.llanquihuetourerp.data.GestorDatos;
import cl.duoc.llanquihuetourerp.data.GestorEntidades;
import cl.duoc.llanquihuetourerp.model.*;

import java.io.IOException;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) {

        // Configuración.
        final Path RUTA_ARCHIVO = Path.of("src/main/resources/datos.txt");

        System.out.println("Bienvenidos a Llanquihue Tour ERP.");
        System.out.println("Cargando base de datos desde archivo...");

        // Cargar datos desde archivo hacia entidades.
        try {
            GestorDatos.leerArchivo(RUTA_ARCHIVO);
        } catch (IOException e) {
            System.err.println("Ocurrió un problema al leer el archivo: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.err.println("Ocurrió un problema al crear un objeto: " + e.getMessage());
        }

        // Mostrar entidades.
        System.out.println(GestorEntidades.leerEntidades());

        //




    }
}