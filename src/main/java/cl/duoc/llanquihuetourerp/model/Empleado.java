package cl.duoc.llanquihuetourerp.model;

/**
 * Representa un empleado, trabajador dependiente de la empresa.
 */
public class Empleado extends Persona implements Registrable {

    private static final int SUELDO_MINIMO = 553_553;

    private int sueldoBruto;

    public Empleado(String nombres, String apellidos, Rut rut, Direccion direccion, int sueldoBruto) {
        super(nombres, apellidos, rut, direccion);
        validaSueldoBruto(sueldoBruto);
        this.sueldoBruto = sueldoBruto;
    }

    public int getSueldoBruto() {
        return sueldoBruto;
    }

    public String getSueldoBrutoFormateado() {
        return String.format("$%,d", sueldoBruto);
    }

    public void setSueldoBruto(int sueldoBruto) {
        validaSueldoBruto(sueldoBruto);
        this.sueldoBruto = sueldoBruto;
    }

    private void validaSueldoBruto(int sueldoBruto) throws IllegalArgumentException {
        if (sueldoBruto < SUELDO_MINIMO) {
            throw new IllegalArgumentException("El Sueldo Bruto no puede ser inferior al sueldo mínimo.");
        }
    }

    @Override
    public String toString() {
        return "El empleado " + getNombres() +
                " " + getApellidos() +
                " tiene el RUT " + getRut() +
                ", la dirección " + getDireccion() +
                " y un sueldo bruto de " + getSueldoBrutoFormateado();
    }

    @Override
    public String registrar() {
        return "Empleado;" + getNombres() + ";" + getApellidos() +
                ";" + getRut().getCuerpo() + ";" + getRut().getVerificador() +
                ";" + getDireccion().getNombreCalle() + ";" + getDireccion().getNumeroCalle() +
                ";" + getDireccion().getComplemento() + ";" + getDireccion().getComuna() +
                ";" + getSueldoBruto() +
                "\n";
    }

    @Override
    public String mostrarDatos() {
        return "Empleado: " + getNombres() + " " + getApellidos() +
                ". RUT " + getRut() +
                ". Dirección: " + getDireccion() +
                ". Sueldo bruto: " + getSueldoBruto() +
                ".";
    }
}