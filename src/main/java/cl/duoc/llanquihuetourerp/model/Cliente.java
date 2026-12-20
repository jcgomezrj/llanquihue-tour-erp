package cl.duoc.llanquihuetourerp.model;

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
                ";" + getDireccion().getComplemento() + ";" + getDireccion().getComuna() +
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
}