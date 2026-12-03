package co.edu.univalle.poe.mvc.model;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.nio.file.NoSuchFileException;

/**
 * Lee palabras.txt y elige una palabra al azar.
 * El archivo se lee completo CADA VEZ que se inicia una partida.
 */

public class BancoPalabras {
    private static final Path RUTA_PALABRAS = Path.of("src/main/java/co/edu/univalle/poe/mvc/model/datos", "palabras.txt");

    private final Path ruta;
    private final Random azar = new Random();

    public BancoPalabras() {
        this(RUTA_PALABRAS);
    }

    public BancoPalabras(Path ruta) {
        this.ruta = ruta;
    }

    /**
     * @throws IOException si el archivo no existe, no se puede leer o no tiene palabras válidas.
     */
    public String elegirAlAzar() throws IOException {
        List<String> palabras = cargarPalabras();
        if (palabras.isEmpty()) {
            throw new IOException("El archivo " + ruta.getFileName() + " está vacío");
        }
        return palabras.get(azar.nextInt(palabras.size()));
    }

    public List<String> cargarPalabras() throws IOException {
        List<String> palabras = new ArrayList<>();

        try (BufferedReader reader = Files.newBufferedReader(ruta)) {
            String linea = reader.readLine();

            while (linea != null) {
                String palabra = linea.trim().toLowerCase(); // Asegurar que la palabra este en minuscula, incluso si no lo esta en el archivo de texto
                if (palabra.matches("[a-zñ]+")) {   // ignora líneas vacías o con caracteres raros
                    palabras.add(palabra);
                }
                linea = reader.readLine();
            }
        } catch (NoSuchFileException e) {
            throw new IOException("No se encontró el archivo " + ruta.getFileName() + ".", e);
        } catch (IOException e) {
            throw new IOException("No se pudo leer el archivo " + ruta.getFileName() + ".", e);
        }
        return palabras;
    }
}
