package co.edu.univalle.poe.mvc.model;

/*Estado en el que se encuentra una partida*/
public enum EstadoPartida {
    EN_CURSO("En curso"),
    VICTORIA("Victoria"),
    DERROTA("Derrota");

    private final String texto;

    EstadoPartida(String texto) {
        this.texto = texto;
    }

    /** Texto que se muestra en pantalla y se escribe en historial.txt. */
    public String getTexto() {
        return texto;
    }

    /** Devuelve el estado a partir del texto guardado en el historial, o null si no coincide. */
    public static EstadoPartida desdeTexto(String texto) {
        for (EstadoPartida e : values()) {
            if (e.texto.equals(texto)) {
                return e;
            }
        }
        return null;
    }
}
