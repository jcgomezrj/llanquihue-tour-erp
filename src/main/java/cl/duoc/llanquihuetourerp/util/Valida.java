package cl.duoc.llanquihuetourerp.util;

/**
 * Provee métodos de validación y sanitización.
 */
public abstract class Valida {

    public static String limpiar(String string) {
        if (string != null) {
            string = string.trim();
            return string;
        }
        return null;
    }

    /**
     * Valida que un objeto no sea null. Si es String, verifica además que no esté vacío.
     * @param obj Cualquier Object, incluyendo String.
     * @param campo El nombre del campo para lanzar una excepción descriptiva.
     * @throws IllegalArgumentException
     */
    public static void noVacioNulo(Object obj, String campo) throws IllegalArgumentException {
        if (obj == null) {
            throw new IllegalArgumentException("El campo \"" + campo + "\" no puede ser nulo.");
        }
        if (obj instanceof String && ((String) obj).isBlank()) {
            throw new IllegalArgumentException("El campo \"" + campo + "\" no puede estar vacío.");
        }
    }
}
