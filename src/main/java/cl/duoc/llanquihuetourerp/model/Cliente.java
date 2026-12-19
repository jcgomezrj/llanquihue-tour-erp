package cl.duoc.llanquihuetourerp.model;

import cl.duoc.llanquihuetourerp.util.Valida;

public class Cliente extends Persona {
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
}