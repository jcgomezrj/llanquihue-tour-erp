package cl.duoc.llanquihuetourerp.model;

import cl.duoc.llanquihuetourerp.data.GestorEntidades;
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
                ";" + getValorTotal() +
                ";" + getFolio() +
                "\n";
    }

    @Override
    public String mostrarDatos() {
        return "Orden de Compra folio: " + getFolio() +
                ". RUT externo: " + getRutExterno() +
                ". Valor total: " + getValorTotalFormateado() +
                ".";
    }

    /**
     * Recibe campos separados por punto y coma y los agrega usando GestorEntidades.
     * @param campos Array de Strings donde el index [0] indica la clase.
     * @param numeroLinea Línea del archivo para mostrar información de debug.
     */
    public static void leerRegistro(String[] campos, int numeroLinea) {

        // Saltar línea si no coincide la cantidad de campos.
        if (campos.length != 5) {
            System.err.println("Línea " + numeroLinea + " tiene un número de campos que no corresponde al requerido.");
            return;
        }

        // Parsear números.
        int campo1 = 0;
        int campo3 = 0;
        int campo4 = 0;
        try {
            campo1 = Integer.parseInt(campos[1]);
            campo3 = Integer.parseInt(campos[3]);
            campo4 = Integer.parseInt(campos[4]);
        } catch (NumberFormatException e) {
            System.err.println("Línea " + numeroLinea + " contiene un valor numérico que no pudo ser convertido.");
            return;
        }

        OrdenDeCompra ordenDeCompra = new OrdenDeCompra(
                new Rut(campo1, campos[2].charAt(0)),
                campo3,
                campo4
                );

        GestorEntidades.agregarEntidad(ordenDeCompra);
    }
}