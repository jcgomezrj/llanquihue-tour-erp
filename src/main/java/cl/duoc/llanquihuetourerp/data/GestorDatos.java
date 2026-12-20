package cl.duoc.llanquihuetourerp.data;

import cl.duoc.llanquihuetourerp.model.*;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/**
 * Provee métodos para interactuar con almacenamiento persistente de datos.
 */
public class GestorDatos {
    public void leerArchivo(Path path) throws IOException {
        try (BufferedReader br = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            String linea;
            int numeroLinea = 0;
            while ((linea = br.readLine()) != null) {
                numeroLinea++;

                // Omitir y registrar líneas en blanco.
                if (linea.isBlank()) {
                    System.err.println("Línea " + numeroLinea + " está en blanco.");
                    continue;
                }

                String campos[] = linea.trim().split(";");
                switch (campos[0]) {
                    case "Producto" -> Producto.leerRegistro(campos, numeroLinea);
                    //case "Cliente" -> Cliente.leerRegistro(campos, numeroLinea);
                    //case "Proveedor" -> Proveedor.leerRegistro(campos, numeroLinea);
                    //case "Empleado" -> Empleado.leerRegistro(campos, numeroLinea);
                    //case "OrdenDeCompra" -> OrdenDeCompra.leerRegistro(campos, numeroLinea);
                    //case "Tarjeta" -> Tarjeta.leerRegistro(campos, numeroLinea);
                    default -> {
                        System.err.println("Línea " + numeroLinea + "no corresponde a ninguna categoría reconocida.");
                        continue;
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error al leer el archivo.");
            return;
        }
    }
}
