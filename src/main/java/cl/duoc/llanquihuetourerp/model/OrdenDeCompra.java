package cl.duoc.llanquihuetourerp.model;

import cl.duoc.llanquihuetourerp.util.Valida;

/**
 * Representa una Orden de Compra.
 */
public class OrdenDeCompra implements Registrable {
    Rut rutExterno;
    int valorTotal;
    int folio;

    public OrdenDeCompra(Rut rutProveedor, int valorTotal, int folio) {
        Valida.noVacioNulo(rutProveedor, "RUT Proveedor");
        validaValorTotal(valorTotal);
        validaFolio(folio);
        this.rutExterno = rutProveedor;
        this.valorTotal = valorTotal;
        this.folio = folio;
    }

    public Rut getRutExterno() {
        return rutExterno;
    }

    public int getValorTotal() {
        return valorTotal;
    }

    public String getValorTotalFormateado() {
        return String.format("$%,d",  valorTotal);
    }

    public int getFolio() {
        return folio;
    }

    public void setRutExterno(Rut rutExterno) {
        Valida.noVacioNulo(rutExterno, "RUT Externo");
        this.rutExterno = rutExterno;
    }

    public void setValorTotal(int valorTotal) {
        validaValorTotal(valorTotal);
        this.valorTotal = valorTotal;
    }

    public void setFolio(int folio) {
        validaFolio(folio);
        this.folio = folio;
    }

    private void validaValorTotal(int valorTotal) throws IllegalArgumentException {
        if (valorTotal < 1) {
            throw new IllegalArgumentException("El Valor Total debe ser mayor a cero.");
        }
    }

    private void validaFolio(int folio) throws IllegalArgumentException {
        if (folio < 1) {
            throw new IllegalArgumentException("El Folio debe ser mayor a cero.");
        }
    }

    @Override
    public String toString() {
        return "Orden de Compra folio " + getFolio() +
                ", asociada al RUT externo " + getRutExterno() +
                ", por un valor total de " + getValorTotalFormateado();
    }

    @Override
    public String registrar() {
        return "OrdenDeCompra;" + getRutExterno().getCuerpo() +
                ";" + getRutExterno().getVerificador() +
                ";" + getValorTotalFormateado() +
                ";" + getFolio();
    }

    @Override
    public String mostrarDatos() {
        return "Orden de Compra folio: " + getFolio() +
                ". RUT externo: " + getRutExterno() +
                ". Valor total: " + getValorTotal() +
                ".";
    }
}