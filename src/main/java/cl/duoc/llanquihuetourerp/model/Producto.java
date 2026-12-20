package cl.duoc.llanquihuetourerp.model;

import cl.duoc.llanquihuetourerp.data.GestorEntidades;
import cl.duoc.llanquihuetourerp.util.Valida;

/**
 * Representa un producto de la empresa.
 */
public class Producto implements Registrable {
    private String codigoProducto;
    private String nombreProducto;
    private int precioProducto;

    public Producto(String codigoProducto, String nombreProducto, int precioProducto) {
        Valida.noVacioNulo(codigoProducto, "Código del Producto");
        Valida.noVacioNulo(nombreProducto, "Nombre del Producto");
        validaPrecioProducto(precioProducto);
        this.codigoProducto = Valida.limpiar(codigoProducto);
        this.nombreProducto = Valida.limpiar(nombreProducto);
        this.precioProducto = precioProducto;
    }

    public String getCodigoProducto() {
        return codigoProducto;
    }

    public String getNombreProducto() {
        return nombreProducto;
    }

    public int getPrecioProducto() {
        return precioProducto;
    }

    public String getPrecioProductoFormateado() {
        return String.format("$%,d", getPrecioProducto());
    }

    public void setCodigoProducto(String codigoProducto) {
        Valida.noVacioNulo(codigoProducto, "Código del Producto");
        this.codigoProducto = Valida.limpiar(codigoProducto);
    }

    public void setNombreProducto(String nombreProducto) {
        Valida.noVacioNulo(nombreProducto, "Nombre del Producto");
        this.nombreProducto = Valida.limpiar(nombreProducto);
    }

    public void setPrecioProducto(int precioProducto) {
        validaPrecioProducto(precioProducto);
        this.precioProducto = precioProducto;
    }

    private void validaPrecioProducto(int precioProducto) throws IllegalArgumentException {
        if (precioProducto < 0) {
            throw new IllegalArgumentException("El precio del producto no puede ser negativo.");
        }
    }

    @Override
    public String toString() {
        return "El producto " + getNombreProducto() +
                ", código " + getCodigoProducto() +
                ", tiene un precio de " + getPrecioProductoFormateado() +
                ".";
    }

    @Override
    public String registrar() {
        return "Producto" + ";" + getCodigoProducto() +
                ";" + getNombreProducto() +
                ";" + getPrecioProducto() +
                "\n";
    }

    @Override
    public String mostrarDatos() {
        return "Producto: " + getNombreProducto() +
                ". Código: " + getCodigoProducto() +
                ". Precio: " + getPrecioProductoFormateado() +
                ".";
    }

    /**
     * Recibe campos separados por punto y coma y los agrega usando GestorEntidades.
     * @param campos Array de Strings donde el index [0] indica la clase.
     * @param numeroLinea Línea del archivo para mostrar información de debug.
     */
    public static void leerRegistro(String[] campos, int numeroLinea) {

        // Saltar línea si no coincide la cantidad de campos.
        if (campos.length != 4) {
            System.err.println("Línea " + numeroLinea + " tiene un número de campos que no corresponde al requerido.");
            return;
        }

        // Parsear números.
        int campo3 = 0;
        try {
            campo3 = Integer.parseInt(campos[3]);
        } catch (NumberFormatException e) {
            System.err.println("Línea " + numeroLinea + " contiene un valor numérico que no pudo ser convertido.");
            return;
        }

        Producto producto = new Producto(
                campos[1],
                campos[2],
                campo3
        );

        GestorEntidades.agregarEntidad(producto);
    }
}