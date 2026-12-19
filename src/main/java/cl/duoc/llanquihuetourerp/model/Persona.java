package cl.duoc.llanquihuetourerp.model;

import cl.duoc.llanquihuetourerp.util.Valida;

/**
 * Representa a una persona natural.
 */
public abstract class Persona {
    private String nombres;
    private String apellidos;
    private Rut rut;
    private Direccion direccion;

    public Persona(String nombres, String apellidos, Rut rut, Direccion direccion) {
        Valida.noVacioNulo(nombres, "Nombres");
        Valida.noVacioNulo(apellidos, "Apellidos");
        Valida.noVacioNulo(rut, "RUT");
        Valida.noVacioNulo(direccion, "Dirección");
        this.nombres = Valida.limpiar(nombres);
        this.apellidos = Valida.limpiar(apellidos);
        this.rut = rut;
        this.direccion = direccion;
    }

    public String getNombres() {
        return nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public Rut getRut() {
        return rut;
    }

    public Direccion getDireccion() {
        return direccion;
    }

    public void setNombres(String nombres) {
        Valida.noVacioNulo(nombres, "Nombres");
        this.nombres = Valida.limpiar(nombres);
    }

    public void setApellidos(String apellidos) {
        Valida.noVacioNulo(apellidos, "Apellidos");
        this.apellidos = Valida.limpiar(apellidos);
    }

    public void setRut(Rut rut) {
        Valida.noVacioNulo(rut, "RUT");
        this.rut = rut;
    }

    public void setDireccion(Direccion direccion) {
        Valida.noVacioNulo(direccion, "Dirección");
        this.direccion = direccion;
    }

    @Override
    public String toString() {
        return "La persona " + getNombres() +
                " " + getApellidos() +
                " tiene el RUT " + getRut() +
                " y la dirección " + getDireccion() +
                ".";
    }
}