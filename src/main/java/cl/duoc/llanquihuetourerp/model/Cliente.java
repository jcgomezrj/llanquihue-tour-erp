package cl.duoc.llanquihuetourerp.model;

import cl.duoc.llanquihuetourerp.data.GestorEntidades;
import cl.duoc.llanquihuetourerp.util.Valida;

public class Cliente extends Persona implements Registrable {
    private Tarjeta tarjeta;

    public Cliente(String nombres, String apellidos, Rut rut, Direccion direccion, Tarjeta tarjeta) {
        super(nombres, apellidos, rut, direccion);
        Valida.noVacioNulo(tarjeta, "Tarjeta");
        this.tarjeta = tarjeta;
    }

    public Tarjeta getTarjeta() {
        return tarjeta;
    }

    public void setTarjeta(Tarjeta tarjeta) {
        Valida.noVacioNulo(tarjeta, "Tarjeta");
        this.tarjeta = tarjeta;
    }

    @Override
    public String toString() {
        return "El cliente " + getNombres() +
                " " + getApellidos() +
                " tiene el RUT " + getRut() +
                ", la dirección " + getDireccion() +
                " y la tarjeta " + getTarjeta();
    }

    @Override
    public String registrar() {
        return "Cliente;" + getNombres() + ";" + getApellidos() +
                ";" + getRut().getCuerpo() + ";" + getRut().getVerificador() +
                ";" + getDireccion().getNombreCalle() + ";" + getDireccion().getNumeroCalle() +
                ";" + getDireccion().getComplemento() + ";" + getDireccion().getComunaConstante() +
                ";" + getTarjeta().getNumeroTarjeta() + ";" + getTarjeta().getTipoTarjeta() +
                "\n";
    }

    @Override
    public String mostrarDatos() {
        return "Cliente: " + getNombres() + " " + getApellidos() +
                ". RUT " + getRut() +
                ". Dirección: " + getDireccion() +
                ". Tarjeta " + getTarjeta() +
                ".";
    }

    /**
     * Recibe campos separados por punto y coma y los agrega usando GestorEntidades.
     * @param campos Array de Strings donde el index [0] indica la clase.
     * @param numeroLinea Línea del archivo para mostrar información de debug.
     */
    public static void leerRegistro(String[] campos, int numeroLinea) {

        // Saltar línea si no coincide la cantidad de campos.
        if (campos.length != 11) {
            System.err.println("Línea " + numeroLinea + " tiene un número de campos que no corresponde al requerido.");
            return;
        }

        // Parsear números.
        int campo3 = 0;
        int campo6 = 0;
        long campo9 = 0L;
        try {
            campo3 = Integer.parseInt(campos[3]);
            campo6 = Integer.parseInt(campos[6]);
            campo9 = Long.parseLong(campos[9]);
        } catch (NumberFormatException e) {
            System.err.println("Línea " + numeroLinea + " contiene un valor numérico que no pudo ser convertido.");
            return;
        }

        Cliente cliente = new Cliente(
                campos[1],
                campos[2],
                new Rut(campo3, campos[4].charAt(0)),
                new Direccion(campos[5], campo6, campos[7], Comunas.valueOf(campos[8])),
                new Tarjeta(campo9, TipoTarjeta.valueOf(campos[10])));

        GestorEntidades.agregarEntidad(cliente);
    }
}