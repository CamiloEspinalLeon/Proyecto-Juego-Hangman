package co.edu.univalle.poe.mvc.model;

public enum ResultadoJugada {
    /** La letra está en la palabra y no se había probado. */
    ACIERTO,
    /** La letra no está en la palabra y no se había probado: cuesta un intento. */
    FALLO,
    /** La letra ya se había probado: no cambia nada. */
    REPETIDA,
    /** El carácter no es una letra válida (a-z, ñ): no cambia nada. */
    INVALIDA,
    /** La partida ya terminó: no se procesan más jugadas. */
    PARTIDA_TERMINADA
}
