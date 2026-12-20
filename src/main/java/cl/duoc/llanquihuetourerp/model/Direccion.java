package cl.duoc.llanquihuetourerp.model;

import cl.duoc.llanquihuetourerp.util.Valida;

/**
 * Representa una dirección postal.
 */
public class Direccion {
    private String nombreCalle;
    private int numeroCalle;
    private String complemento;
    private Comunas comuna;

    public Direccion(String nombreCalle, int numeroCalle, String complemento, Comunas comuna) {
        Valida.noVacioNulo(nombreCalle, "Nombre de Calle");
        validaNumeroCalle(numeroCalle);
        validaComplemento(complemento);
        Valida.noVacioNulo(comuna, "Comuna");
        this.nombreCalle = Valida.limpiar(nombreCalle);
        this.numeroCalle = numeroCalle;
        this.complemento = Valida.limpiar(complemento);
        this.comuna = comuna;
    }

    public String getNombreCalle() {
        return nombreCalle;
    }

    public int getNumeroCalle() {
        return numeroCalle;
    }

    public String getComplemento() {
        return complemento;
    }

    public Comunas getComuna() {
        return comuna;
    }

    public String getComunaConstante() {
        return comuna.name();
    }

    public void setNombreCalle(String nombreCalle) {
        Valida.noVacioNulo(nombreCalle, "Nombre de Calle");
        this.nombreCalle = Valida.limpiar(nombreCalle);
    }

    public void setNumeroCalle(int numeroCalle) {
        validaNumeroCalle(numeroCalle);
        this.numeroCalle = numeroCalle;
    }

    public void setComplemento(String complemento) {
        validaComplemento(complemento);
        this.complemento = Valida.limpiar(complemento);
    }

    public void setComuna(Comunas comuna) {
        Valida.noVacioNulo(comuna, "Comuna");
        this.comuna = comuna;
    }

    private void validaNumeroCalle(int numeroCalle) throws IllegalArgumentException {
        if (numeroCalle <= 0) {
            throw new IllegalArgumentException("El Número de Calle debe ser mayor a cero.");
        }
    }

    private void validaComplemento(String complemento) {
        if (complemento == null) {
            throw new IllegalArgumentException("El Complemento no puede ser nulo.");
        }
    }

    @Override
    public String toString() {
        return getNombreCalle() + " " + getNumeroCalle() +
                (!getComplemento().isBlank() ? " " + getComplemento() : "") +
                ", " + getComuna();
    }
}