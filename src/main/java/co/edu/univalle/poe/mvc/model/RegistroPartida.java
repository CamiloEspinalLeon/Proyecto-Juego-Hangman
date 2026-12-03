package co.edu.univalle.poe.mvc.model;

/** Una línea de historial.txt: nombre,palabra,resultado,errores  (ej. Sara,palabra,Victoria,2). */
public class RegistroPartida {

    private final String nombre;
    private final String palabra;
    private final EstadoPartida resultado;
    private final int errores;

    public RegistroPartida(String nombre, String palabra, EstadoPartida resultado, int errores) {
        this.nombre = nombre;
        this.palabra = palabra;
        this.resultado = resultado;
        this.errores = errores;
    }

    public String getNombre() {
        return nombre;
    }

    public String getPalabra() {
        return palabra;
    }

    public EstadoPartida getResultado() {
        return resultado;
    }

    public int getErrores() {
        return errores;
    }

    /** Formato exacto que se escribe en el archivo. */
    public String aLinea() {
        return nombre + "," + palabra + "," + resultado.getTexto() + "," + errores;
    }

    /** Convierte una línea del archivo en un registro; devuelve null si la línea está mal formada. */
    public static RegistroPartida desdeLinea(String linea) {
        String[] partes = linea.split(",");
        if (partes.length != 4) {
            return null;
        }
        EstadoPartida resultado = EstadoPartida.desdeTexto(partes[2].trim());
        if (resultado == null) {
            return null;
        }
        try {
            return new RegistroPartida(partes[0].trim(), partes[1].trim(), resultado,
                    Integer.parseInt(partes[3].trim()));
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
