package co.edu.univalle.poe.mvc.model;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

public class Partida {
    public static final int MAX_ERRORES = 6;

    private final String palabra;
    private final boolean[] reveladas;
    private final Set<Character> probadas = new LinkedHashSet<>();
    private int errores;
    private int ultimasOcurrencias;
    private EstadoPartida estado = EstadoPartida.EN_CURSO;

    public Partida(String palabra) {
        if (palabra == null || palabra.isEmpty()) {
            throw new IllegalArgumentException("La palabra secreta no puede estar vacía");
        }
        this.palabra = palabra.toLowerCase();
        this.reveladas = new boolean[this.palabra.length()];
    }

    /**
     * Procesa una letra tecleada.
     */
    public ResultadoJugada jugar(char tecla) {
        if (estado != EstadoPartida.EN_CURSO) {
            return ResultadoJugada.PARTIDA_TERMINADA;
        }

        char letra = Character.toLowerCase(tecla);
        if (!esLetraValida(letra)) {
            return ResultadoJugada.INVALIDA;
        }
        if (!probadas.add(letra)) {          // add devuelve false si ya estaba
            return ResultadoJugada.REPETIDA;
        }

        ultimasOcurrencias = 0;
        for (int i = 0; i < palabra.length(); i++) {
            if (palabra.charAt(i) == letra) {
                reveladas[i] = true;
                ultimasOcurrencias++;
            }
        }

        if (ultimasOcurrencias > 0) {
            if (todasReveladas()) {
                estado = EstadoPartida.VICTORIA;
            }
            return ResultadoJugada.ACIERTO;
        }

        errores++;
        if (errores >= MAX_ERRORES) {
            estado = EstadoPartida.DERROTA;
        }
        return ResultadoJugada.FALLO;
    }

    public static boolean esLetraValida(char c) {
        return (c >= 'a' && c <= 'z') || c == 'ñ';
    }

    private boolean todasReveladas() {
        for (boolean b : reveladas) {
            if (!b) {
                return false;
            }
        }
        return true;
    }


    public int getLongitud() {
        return palabra.length();
    }

    /** Letra de la posición i si ya se descubrió; si no, null (casilla vacía). */
    public Character getLetraVisible(int i) {
        return reveladas[i] ? palabra.charAt(i) : null;
    }

    /** La palabra secreta. La vista solo debe mostrarla cuando la partida termina. */
    public String getPalabra() {
        return palabra;
    }

    public int getErrores() {
        return errores;
    }

    public int getIntentosRestantes() {
        return MAX_ERRORES - errores;
    }

    /** Cuántas veces apareció la última letra acertada. */
    public int getUltimasOcurrencias() {
        return ultimasOcurrencias;
    }

    public Set<Character> getProbadas() {
        return Collections.unmodifiableSet(probadas);
    }

    public EstadoPartida getEstado() {
        return estado;
    }

    public boolean estaTerminada() {
        return estado != EstadoPartida.EN_CURSO;
    }
}
