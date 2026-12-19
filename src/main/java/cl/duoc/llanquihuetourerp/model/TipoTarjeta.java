package cl.duoc.llanquihuetourerp.model;

/**
 * Enumera tipos de tarjeta.
 */
public enum TipoTarjeta {
    DEBITO("Débito"),
    CREDITO("Crédito"),
    PREPAGO("Prepago");

    private final String tipoTarjeta;

    TipoTarjeta(String tipoTarjeta) {
        this.tipoTarjeta = tipoTarjeta;
    }

    public String getTipoTarjeta() {
        return tipoTarjeta;
    }

    @Override
    public String toString() {
        return getTipoTarjeta();
    }
}