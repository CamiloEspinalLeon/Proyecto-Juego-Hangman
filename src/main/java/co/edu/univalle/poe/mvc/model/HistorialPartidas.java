/** Clase que administra la lectura y escritura incremental de partidas en historial.txt */
package co.edu.univalle.poe.mvc.model;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.charset.StandardCharsets;
import java.nio.file.AccessDeniedException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

public class HistorialPartidas {

    public static final Path RUTA_HISTORIAL = Path.of(
            "src/main/java/co/edu/univalle/poe/mvc/model/datos",
            "historial.txt"
    );

    private final Path ruta;

    /** Inicializa el gestor usando la ruta predeterminada de historial.txt */
    public HistorialPartidas() {
        this(RUTA_HISTORIAL);
    }

    /** Inicializa el gestor con una ruta personalizada */
    public HistorialPartidas(Path ruta) {
        this.ruta = ruta;
    }

    /** Agrega una sola línea al final de historial.txt conservando los registros previos */
    public void agregar(RegistroPartida registro) throws IOException {
        try {
            Path directorioPadre = ruta.getParent();
            if (directorioPadre != null) {
                Files.createDirectories(directorioPadre);
            }
            boolean saltoPrevio = necesitaSaltoInicial();
            try (BufferedWriter writer = Files.newBufferedWriter(
                    ruta,
                    StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND)) {
                if (saltoPrevio) {
                    writer.newLine();
                }
                writer.write(registro.aLinea());
                writer.newLine();
            }
        } catch (AccessDeniedException e) {
            throw new IOException("Acceso denegado al escribir en " + ruta.getFileName() + ".", e);
        } catch (IOException e) {
            throw new IOException("No se pudo guardar la partida en " + ruta.getFileName() + ".", e);
        }
    }

    /** Lee todas las partidas válidas almacenadas en historial.txt */
    public List<RegistroPartida> leerTodos() throws IOException {
        List<RegistroPartida> registros = new ArrayList<>();
        if (!Files.exists(ruta)) {
            return registros;
        }
        try (BufferedReader reader = Files.newBufferedReader(ruta, StandardCharsets.UTF_8)) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                if (!linea.isBlank()) {
                    RegistroPartida registro = RegistroPartida.desdeLinea(linea);
                    if (registro != null) {
                        registros.add(registro);
                    }
                }
            }
        } catch (NoSuchFileException e) {
            return registros;
        } catch (AccessDeniedException e) {
            throw new IOException("Acceso denegado al leer " + ruta.getFileName() + ".", e);
        } catch (IOException e) {
            throw new IOException("No se pudo leer el archivo " + ruta.getFileName() + ".", e);
        }
        return registros;
    }

    /** Indica si el archivo de historial existe en disco */
    public boolean existe() {
        return Files.exists(ruta);
    }

    /** Para comprobar si un archivo existente con datos, carece de salto de línea final */
    private boolean necesitaSaltoInicial() throws IOException {
        if (!Files.exists(ruta) || Files.size(ruta) == 0) {
            return false;
        }
        try (RandomAccessFile raf = new RandomAccessFile(ruta.toFile(), "r")) {
            raf.seek(raf.length() - 1);
            int ultimoByte = raf.read();
            return ultimoByte != '\n' && ultimoByte != '\r';
        }
    }
}