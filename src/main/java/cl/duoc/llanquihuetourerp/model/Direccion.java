package cl.duoc.llanquihuetourerp.model;

/**
 * Representa una dirección postal.
 */
public class Direccion {
    private String nombreCalle;
    private int numeroCalle;
    private String complemento;
    private Comunas comuna;

    public Direccion(String nombreCalle, int numeroCalle, String complemento, Comunas comuna) {
        validaNombreCalle(nombreCalle);
        validaNumeroCalle(numeroCalle);
        validaComplemento(complemento);
        validaComuna(comuna);
        this.nombreCalle = limpiar(nombreCalle);
        this.numeroCalle = numeroCalle;
        this.complemento = limpiar(complemento);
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

    public void setNombreCalle(String nombreCalle) {
        validaNombreCalle(nombreCalle);
        this.nombreCalle = limpiar(nombreCalle);
    }

    public void setNumeroCalle(int numeroCalle) {
        validaNumeroCalle(numeroCalle);
        this.numeroCalle = numeroCalle;
    }

    public void setComplemento(String complemento) {
        validaComplemento(complemento);
        this.complemento = limpiar(complemento);
    }

    public void setComuna(Comunas comuna) {
        validaComuna(comuna);
        this.comuna = comuna;
    }

    private String limpiar(String texto) {
        if (texto != null) {
            return texto.trim();
        }
        return null;
    }

    private void validaNombreCalle(String nombreCalle) throws IllegalArgumentException {
        if (nombreCalle == null ||  nombreCalle.isBlank()) {
            throw new IllegalArgumentException("El Nombre de Calle no puede estar vacío.");
        }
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

    private void validaComuna(Comunas comuna) {
        if (comuna == null) {
            throw new IllegalArgumentException("La Comuna no puede ser nula.");
        }
    }

    @Override
    public String toString() {
        return "Dirección: " + getNombreCalle() + " " + getNumeroCalle() +
                (!getComplemento().isBlank() ? " " + getComplemento() : "") +
                ", " + getComuna() +
                ".";
    }
}