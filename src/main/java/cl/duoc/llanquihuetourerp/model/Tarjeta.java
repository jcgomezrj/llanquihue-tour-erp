package cl.duoc.llanquihuetourerp.model;

import cl.duoc.llanquihuetourerp.util.Valida;

/**
 * Representa una tarjeta bancaria.
 */
public class Tarjeta implements Registrable {
    private long numeroTarjeta;
    private TipoTarjeta tipoTarjeta;

    public Tarjeta(long numeroTarjeta, TipoTarjeta tipoTarjeta) {
        validarNumeroTarjeta(numeroTarjeta);
        Valida.noVacioNulo(tipoTarjeta, "Tipo de Tarjeta");
        this.numeroTarjeta = numeroTarjeta;
        this.tipoTarjeta = tipoTarjeta;
    }

    public long getNumeroTarjeta() {
        return numeroTarjeta;
    }

    public TipoTarjeta getTipoTarjeta() {
        return tipoTarjeta;
    }

    public String getNumeroTarjetaFormateado() {
        StringBuilder sb = new StringBuilder();
        String numeroString = Long.toString(numeroTarjeta);
        int contador = 0;
        for (char c : numeroString.toCharArray()) {
            if (contador == 4) {
                sb.append('-');
                contador = 0;
            }
            sb.append(c);
            contador++;
        }
        return sb.toString();
    }

    public void setNumeroTarjeta(long numeroTarjeta) {
        validarNumeroTarjeta(numeroTarjeta);
        this.numeroTarjeta = numeroTarjeta;
    }

    public void setTipoTarjeta(TipoTarjeta tipoTarjeta) {
        Valida.noVacioNulo(tipoTarjeta, "Tipo de Tarjeta");
        this.tipoTarjeta = tipoTarjeta;
    }

    private void validarNumeroTarjeta(long numeroTarjeta) throws IllegalArgumentException {
        if  (numeroTarjeta < 1000_0000_0000_0000L || numeroTarjeta > 9999_9999_9999_9999L) {
            throw new IllegalArgumentException("El Número de Tarjeta debe tener 16 dígitos.");
        }
    }

    @Override
    public String toString() {
        return getTipoTarjeta() + " número " + getNumeroTarjetaFormateado();
    }

    @Override
    public String registrar() {
        return "Tarjeta;" + getNumeroTarjeta() +
                ";" + getTipoTarjeta();
    }

    @Override
    public String mostrarDatos() {
        return "Tarjeta: " + getTipoTarjeta() +
                ". Número: " + getNumeroTarjetaFormateado();
    }
}