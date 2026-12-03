/** Controlador principal de la vista Hangman bajo el patrón MVC */
package co.edu.univalle.poe.mvc.controller;

import co.edu.univalle.poe.mvc.model.BancoPalabras;
import co.edu.univalle.poe.mvc.model.EstadoPartida;
import co.edu.univalle.poe.mvc.model.HistorialPartidas;
import co.edu.univalle.poe.mvc.model.Partida;
import co.edu.univalle.poe.mvc.model.RegistroPartida;
import co.edu.univalle.poe.mvc.model.ResultadoJugada;
import co.edu.univalle.poe.mvc.model.ValidadorNombre;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.VBox;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

public class HangmanController {

    private Partida partida;
    private String nombreJugador;
    private final BancoPalabras bancoPalabras = new BancoPalabras();
    private final HistorialPartidas historialPartidas = new HistorialPartidas();

    @FXML
    private TextField txtNombre;

    @FXML
    private VBox panelTablero;

    @FXML
    private FlowPane panelCasillas;

    @FXML
    private Label lblInstruccion;

    @FXML
    private Label lblIntentos;

    @FXML
    private Label lblLetrasProbadas;

    @FXML
    private Label lblMensaje;

    @FXML
    private Label lblResultado;

    @FXML
    private Label lblErrorGuardado;

    @FXML
    private Label lblMensajeHistorial;

    @FXML
    private TableView<RegistroPartida> tablaHistorial;

    @FXML
    private TableColumn<RegistroPartida, String> colNombre;

    @FXML
    private TableColumn<RegistroPartida, String> colPalabra;

    @FXML
    private TableColumn<RegistroPartida, String> colResultado;

    @FXML
    private TableColumn<RegistroPartida, Number> colErrores;

    /** Configura las columnas de la tabla y el estado visual inicial */
    @FXML
    public void initialize() {
        colNombre.setCellValueFactory(dato -> new SimpleStringProperty(dato.getValue().getNombre()));
        colPalabra.setCellValueFactory(dato -> new SimpleStringProperty(dato.getValue().getPalabra()));
        colResultado.setCellValueFactory(dato -> new SimpleStringProperty(dato.getValue().getResultado().getTexto()));
        colErrores.setCellValueFactory(dato -> new SimpleIntegerProperty(dato.getValue().getErrores()));

        ocultarNodo(lblResultado);
        ocultarNodo(lblErrorGuardado);
        ocultarNodo(tablaHistorial);
    }

    /** Registra filtros de teclado sobre la escena para capturar letras directamente */
    public void registrarTeclado(Scene escena) {
        escena.addEventFilter(KeyEvent.KEY_PRESSED, evento -> {
            if (partida != null && !partida.estaTerminada()) {
                if (evento.getCode() == KeyCode.SPACE || evento.getCode() == KeyCode.ENTER) {
                    lblMensaje.setText("«Espacio» no es una letra válida.");
                    evento.consume();
                }
            }
        });

        escena.addEventFilter(KeyEvent.KEY_TYPED, this::alTeclear);
    }

    /** Valida el nombre, lee palabras.txt e inicia una nueva ronda */
    @FXML
    public void onNuevaPartida() {
        ocultarNodo(lblResultado);
        ocultarNodo(lblErrorGuardado);
        panelTablero.getStyleClass().remove("error");

        String errorNombre = ValidadorNombre.validar(txtNombre.getText());
        if (errorNombre != null) {
            lblMensaje.setText(errorNombre);
            panelTablero.getStyleClass().add("error");
            return;
        }

        try {
            String palabraSecreta = bancoPalabras.elegirAlAzar();
            this.nombreJugador = txtNombre.getText().trim();
            this.partida = new Partida(palabraSecreta);

            txtNombre.setDisable(true);
            lblInstruccion.setText("Pulsa una letra en el teclado");
            lblMensaje.setText("Partida iniciada.");
            actualizarTablero();
        } catch (IOException e) {
            lblMensaje.setText(e.getMessage());
            panelTablero.getStyleClass().add("error");
        }
    }

    /** Procesa las pulsaciones de teclado cuando hay una partida activa */
    private void alTeclear(KeyEvent evento) {
        if (partida == null || partida.estaTerminada()) {
            return;
        }
        String caracter = evento.getCharacter();
        if (caracter == null || caracter.isEmpty()) {
            return;
        }
        char tecla = caracter.charAt(0);
        if (tecla == '\r' || tecla == '\n' || tecla == '\t' || tecla == '\b') {
            return;
        }
        evento.consume();
        procesarJugada(tecla);
    }

    /** Ejecuta una jugada en el modelo y actualiza los mensajes y casillas */
    private void procesarJugada(char tecla) {
        ResultadoJugada resultado = partida.jugar(tecla);
        char letraMayus = Character.toUpperCase(tecla);

        mostrarMensajeJugada(resultado, letraMayus, partida.getUltimasOcurrencias());
        actualizarTablero();

        if (partida.estaTerminada()) {
            terminarPartida();
        }
    }

    /** Muestra en pantalla el resultado inmediato de la tecla ingresada */
    private void mostrarMensajeJugada(ResultadoJugada resultado, char letra, int ocurrencias) {
        switch (resultado) {
            case ACIERTO:
                String veces = ocurrencias == 1 ? "1 vez." : ocurrencias + " veces.";
                lblMensaje.setText("La letra " + letra + " aparece " + veces);
                break;
            case FALLO:
                lblMensaje.setText("La letra " + letra + " no está en la palabra. Pierdes un intento.");
                break;
            case REPETIDA:
                lblMensaje.setText("La letra " + letra + " ya fue probada.");
                break;
            case INVALIDA:
                lblMensaje.setText("«" + letra + "» no es una letra válida.");
                break;
            case PARTIDA_TERMINADA:
                break;
        }
    }

    /** Cierra la partida, revela la palabra y persiste una sola línea en historial.txt */
    private void terminarPartida() {
        txtNombre.setDisable(false);
        lblInstruccion.setText("Partida finalizada. Pulsa Nueva partida para volver a jugar.");

        lblResultado.getStyleClass().removeAll("victoria", "derrota");
        if (partida.getEstado() == EstadoPartida.VICTORIA) {
            lblResultado.setText("Victoria");
            lblResultado.getStyleClass().add("victoria");
        } else {
            lblResultado.setText("Derrota");
            lblResultado.getStyleClass().add("derrota");
            revelarPalabra();
        }
        mostrarNodo(lblResultado);

        RegistroPartida registro = new RegistroPartida(
                nombreJugador,
                partida.getPalabra(),
                partida.getEstado(),
                partida.getErrores()
        );

        try {
            historialPartidas.agregar(registro);
            actualizarHistorialSiEstaVisible();
        } catch (IOException e) {
            lblErrorGuardado.setText("Error al guardar historial: " + e.getMessage());
            mostrarNodo(lblErrorGuardado);
        }
    }

    /** Muestra las letras no adivinadas en rojo al finalizar por derrota */
    private void revelarPalabra() {
        panelCasillas.getChildren().clear();
        String palabra = partida.getPalabra();
        for (int i = 0; i < palabra.length(); i++) {
            Label casilla = new Label(String.valueOf(Character.toUpperCase(palabra.charAt(i))));
            casilla.getStyleClass().add("casilla");
            if (partida.getLetraVisible(i) == null) {
                casilla.getStyleClass().add("no-descubierta");
            }
            panelCasillas.getChildren().add(casilla);
        }
    }

    /** Redibuja las casillas Label, el contador de intentos y las letras probadas */
    private void actualizarTablero() {
        panelCasillas.getChildren().clear();
        for (int i = 0; i < partida.getLongitud(); i++) {
            Character letra = partida.getLetraVisible(i);
            String texto = (letra == null) ? "" : String.valueOf(Character.toUpperCase(letra));
            Label casilla = new Label(texto);
            casilla.getStyleClass().add("casilla");
            panelCasillas.getChildren().add(casilla);
        }

        lblIntentos.setText("Intentos restantes: " + partida.getIntentosRestantes() + " de " + Partida.MAX_ERRORES);

        if (partida.getProbadas().isEmpty()) {
            lblLetrasProbadas.setText("Letras probadas: —");
        } else {
            String lista = partida.getProbadas().stream()
                    .map(c -> String.valueOf(Character.toUpperCase(c)))
                    .collect(Collectors.joining(", "));
            lblLetrasProbadas.setText("Letras probadas: " + lista);
        }
    }

    /** Lee historial.txt y muestra los registros en la tabla de la interfaz */
    @FXML
    public void onVerHistorial() {
        try {
            if (!historialPartidas.existe()) {
                lblMensajeHistorial.setText("No hay partidas guardadas.");
                ocultarNodo(tablaHistorial);
                return;
            }
            List<RegistroPartida> registros = historialPartidas.leerTodos();
            if (registros.isEmpty()) {
                lblMensajeHistorial.setText("No hay partidas guardadas.");
                ocultarNodo(tablaHistorial);
            } else {
                tablaHistorial.setItems(FXCollections.observableArrayList(registros));
                mostrarNodo(tablaHistorial);
                String texto = registros.size() == 1 ? "1 partida guardada." : registros.size() + " partidas guardadas.";
                lblMensajeHistorial.setText(texto);
            }
        } catch (IOException e) {
            lblMensajeHistorial.setText(e.getMessage());
            ocultarNodo(tablaHistorial);
        }
    }

    /** Refresca la tabla automáticamente al terminar una partida si el historial estaba abierto */
    private void actualizarHistorialSiEstaVisible() {
        if (tablaHistorial.isVisible() || !lblMensajeHistorial.getText().isEmpty()) {
            onVerHistorial();
        }
    }

    private void mostrarNodo(Node nodo) {
        nodo.setVisible(true);
        nodo.setManaged(true);
    }

    private void ocultarNodo(Node nodo) {
        nodo.setVisible(false);
        nodo.setManaged(false);
    }
}