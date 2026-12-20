package cl.duoc.llanquihuetourerp.model;

import cl.duoc.llanquihuetourerp.data.GestorEntidades;

import java.io.Serializable;

/**
 * Representa un proveedor persona natural.
 */
public class Proveedor extends Persona implements Registrable {
    private int atrasosEntrega;

    public Proveedor(String nombres, String apellidos, Rut rut, Direccion direccion, int atrasosEntrega) {
        super(nombres, apellidos, rut, direccion);
        validarAtrasosEntrega(atrasosEntrega);
        this.atrasosEntrega = atrasosEntrega;
    }

    public int getAtrasosEntrega() {
        return atrasosEntrega;
    }

    public void setAtrasosEntrega(int atrasosEntrega) {
        validarAtrasosEntrega(atrasosEntrega);
        this.atrasosEntrega = atrasosEntrega;
    }

    private void validarAtrasosEntrega(int atrasosEntrega) throws IllegalArgumentException {
        if (atrasosEntrega < 0) {
            throw new IllegalArgumentException("Los Atrasos de Entrega no pueden ser negativos.");
        }
    }

    @Override
    public String toString() {
        return "El proveedor " + getNombres() +
                " " + getApellidos() +
                " tiene el RUT " + getRut() +
                ", la dirección " + getDireccion() +
                " y " + getAtrasosEntrega() + " entregas atrasadas acumuladas.";
    }

    @Override
    public String registrar() {
        return "Proveedor;" + getNombres() + ";" + getApellidos() +
                ";" + getRut().getCuerpo() + ";" + getRut().getVerificador() +
                ";" + getDireccion().getNombreCalle() + ";" + getDireccion().getNumeroCalle() +
                ";" + getDireccion().getComplemento() + ";" + getDireccion().getComunaConstante() +
                ";" + getAtrasosEntrega() +
                "\n";
    }

    @Override
    public String mostrarDatos() {
        return "Proveedor: " + getNombres() + " " + getApellidos() +
                ". RUT " + getRut() +
                ". Dirección: " + getDireccion() +
                ". Atrasos de entrega: " + getAtrasosEntrega() +
                ".";
    }

    /**
     * Recibe campos separados por punto y coma y los agrega usando GestorEntidades.
     * @param campos Array de Strings donde el index [0] indica la clase.
     * @param numeroLinea Línea del archivo para mostrar información de debug.
     */
    public static void leerRegistro(String[] campos, int numeroLinea) {

        // Saltar línea si no coincide la cantidad de campos.
        if (campos.length != 10) {
            System.err.println("Línea " + numeroLinea + " tiene un número de campos que no corresponde al requerido.");
            return;
        }

        // Parsear números.
        int campo3 = 0;
        int campo6 = 0;
        int campo9 = 0;
        try {
            campo3 = Integer.parseInt(campos[3]);
            campo6 = Integer.parseInt(campos[6]);
            campo9 = Integer.parseInt(campos[9]);
        } catch (NumberFormatException e) {
            System.err.println("Línea " + numeroLinea + " contiene un valor numérico que no pudo ser convertido.");
            return;
        }

        Proveedor proveedor = new Proveedor(
                campos[1],
                campos[2],
                new Rut(campo3, campos[4].charAt(0)),
                new Direccion(campos[5], campo6, campos[7], Comunas.valueOf(campos[8])),
                campo9);

        GestorEntidades.agregarEntidad(proveedor);
    }
}