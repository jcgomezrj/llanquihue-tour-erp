package cl.duoc.llanquihuetourerp.model;

import java.util.ArrayList;
import java.util.List;

public class GestorEntidades {
    private final List<Registrable> listaRegistrables = new ArrayList<>();

    public void agregarEntidad(Registrable entidad) throws IllegalArgumentException {
        if (entidad == null) {
            throw new IllegalArgumentException("El registro no puede ser nulo.");
        }
        listaRegistrables.add(entidad);
    }

    public List leerEntidades() {
        return listaRegistrables;
    }




}
