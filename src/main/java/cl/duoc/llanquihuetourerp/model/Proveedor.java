package cl.duoc.llanquihuetourerp.model;

import cl.duoc.llanquihuetourerp.util.Valida;

public class Proveedor extends Persona {
    OrdenDeCompra ultimaOrdenDeCompra;

    public Proveedor(String nombres, String apellidos, Rut rut, Direccion direccion, OrdenDeCompra ultimaOrdenDeCompra) {
        super(nombres, apellidos, rut, direccion);
        Valida.noVacioNulo(ultimaOrdenDeCompra, "Última Orden de Compra");
        this.ultimaOrdenDeCompra = ultimaOrdenDeCompra;
    }
}
