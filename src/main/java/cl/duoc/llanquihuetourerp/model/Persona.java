package cl.duoc.llanquihuetourerp.model;

/**
 * Representa a una persona natural.
 */
public abstract class Persona {
    private String nombres;
    private String apellidos;
    private Rut rut;
    private Direccion direccion;

    public Persona(String nombres, String apellidos, Rut rut, Direccion direccion) {

        this.nombres = nombres;
        this.apellidos = apellidos;
        this.rut = rut;
        this.direccion = direccion;
    }



}
