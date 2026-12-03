/** Esta clase valida que el nombre del jugador tenga contenido adentro y no incluya comas, para asegurar la integridad del formato CSV en historial.txt.
 */
package co.edu.univalle.poe.mvc.model;

public final class ValidadorNombre {

    private ValidadorNombre() {
    }

    public static String validar(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            return "Escribe el nombre del jugador para iniciar la partida.";
        }
        if (nombre.contains(",")) {
            return "El nombre no puede contener comas (,).";
        }
        /** retorna null si el nombre es válido, o envía un mensaje al usuario si fue inválido **/
        return null;
    }
}
