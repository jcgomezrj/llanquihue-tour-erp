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

    public static List leerEntidades() {
        return listaRegistrables;
    }

    // filtrado de entidades


}
