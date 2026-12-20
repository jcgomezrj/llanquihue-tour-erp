package cl.duoc.llanquihuetourerp.data;

import cl.duoc.llanquihuetourerp.model.Registrable;

import java.util.ArrayList;
import java.util.List;

/**
 * Provee métodos para interactuar con objetos de distintas clases.
 */
public class GestorEntidades {
    private static final List<Registrable> listaRegistrables = new ArrayList<>();

    public static void agregarEntidad(Registrable entidad) throws IllegalArgumentException {
        if (entidad == null) {
            throw new IllegalArgumentException("El registro no puede ser nulo.");
        }
        listaRegistrables.add(entidad);
    }

    public static String leerEntidades() {
        StringBuilder sb = new StringBuilder();
        for (Registrable registrable : listaRegistrables) {
            sb.append(registrable.mostrarDatos() + "\n");
        }
        return sb.toString();
    }



    // filtrado de entidades


}
