package cl.duoc.llanquihuetourerp.model;

/**
 * Representa un proveedor persona natural.
 */
public class Proveedor extends Persona {
    private int atrasosEntrega;

    public Proveedor(String nombres, String apellidos, Rut rut, Direccion direccion, int atrasosEntrega) {
        super(nombres, apellidos, rut, direccion);
        validarAtrasosEntrega(atrasosEntrega);
        this.atrasosEntrega = atrasosEntrega;
    }

    public int getAtrasosEntrega() {
        return atrasosEntrega;
    }

    public void setAtrasosEntrega(int atrasosEntrega) {
        validarAtrasosEntrega(atrasosEntrega);
        this.atrasosEntrega = atrasosEntrega;
    }

    private void validarAtrasosEntrega(int atrasosEntrega) throws IllegalArgumentException {
        if (atrasosEntrega < 0) {
            throw new IllegalArgumentException("Los Atrasos de Entrega no pueden ser negativos.");
        }
    }

    @Override
    public String toString() {
        return "El proveedor " + getNombres() +
                " " + getApellidos() +
                " tiene el RUT " + getRut() +
                ", la dirección " + getDireccion() +
                " y " + getAtrasosEntrega() + " entregas atrasadas acumuladas.";
    }
}