package cl.duoc.llanquihuetourerp.model;

import cl.duoc.llanquihuetourerp.data.GestorEntidades;

/**
 * Representa un empleado, trabajador dependiente de la empresa.
 */
public class Empleado extends Persona implements Registrable {

    private static final int SUELDO_MINIMO = 553_553;

    private int sueldoBruto;

    public Empleado(String nombres, String apellidos, Rut rut, Direccion direccion, int sueldoBruto) {
        super(nombres, apellidos, rut, direccion);
        validaSueldoBruto(sueldoBruto);
        this.sueldoBruto = sueldoBruto;
    }

    public int getSueldoBruto() {
        return sueldoBruto;
    }

    public String getSueldoBrutoFormateado() {
        return String.format("$%,d", sueldoBruto);
    }

    public void setSueldoBruto(int sueldoBruto) {
        validaSueldoBruto(sueldoBruto);
        this.sueldoBruto = sueldoBruto;
    }

    private void validaSueldoBruto(int sueldoBruto) throws IllegalArgumentException {
        if (sueldoBruto < SUELDO_MINIMO) {
            throw new IllegalArgumentException("El Sueldo Bruto no puede ser inferior al sueldo mínimo.");
        }
    }

    @Override
    public String toString() {
        return "El empleado " + getNombres() +
                " " + getApellidos() +
                " tiene el RUT " + getRut() +
                ", la dirección " + getDireccion() +
                " y un sueldo bruto de " + getSueldoBrutoFormateado();
    }

    @Override
    public String registrar() {
        return "Empleado;" + getNombres() + ";" + getApellidos() +
                ";" + getRut().getCuerpo() + ";" + getRut().getVerificador() +
                ";" + getDireccion().getNombreCalle() + ";" + getDireccion().getNumeroCalle() +
                ";" + getDireccion().getComplemento() + ";" + getDireccion().getComunaConstante() +
                ";" + getSueldoBruto() +
                "\n";
    }

    @Override
    public String mostrarDatos() {
        return "Empleado: " + getNombres() + " " + getApellidos() +
                ". RUT " + getRut() +
                ". Dirección: " + getDireccion() +
                ". Sueldo bruto: " + getSueldoBrutoFormateado() +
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

        Empleado empleado = new Empleado(
                campos[1],
                campos[2],
                new Rut(campo3, campos[4].charAt(0)),
                new Direccion(campos[5], campo6, campos[7], Comunas.valueOf(campos[8])),
                campo9);

        GestorEntidades.agregarEntidad(empleado);
    }
}