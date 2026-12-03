/**package co.edu.univalle.poe.mvc.controller;

import co.edu.univalle.poe.mvc.model.Estado;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.util.List;

public class RecordController {
    @FXML
    private TextField txtNombre;
    @FXML
    private TextField txtPuntaje;


    private Estado estado;


    @FXML
    public void guardarDatos(){

        //Validar que los datos esten bien diligenciados

        //estado = record.saveRecord(txtNombre.getText(),Integer.parseInt(txtPuntaje.getText()));


        mostrarMensaje(estado, "");
    }

    private void mostrarMensaje(Estado estado, String salida){
        Alert alerta;
        switch(estado){
            case GUARDADO_OK:
                alerta = new Alert(Alert.AlertType.INFORMATION);
                alerta.setTitle("Guardado exitoso");
                alerta.setHeaderText("Datos Guardados");
                alerta.setContentText("Se han guardado el nombre y puntaje");
                alerta.showAndWait();


                break;
            case GUARDADO_ERROR:

                alerta = new Alert(Alert.AlertType.ERROR);
                alerta.setTitle("Error al guardar los datos");
                alerta.setHeaderText("Datos NO Guardados");
                alerta.setContentText("Se ha presentado una falla al guardar el archivo");
                alerta.showAndWait();

                break;
            case CARGADO_ERROR:
                break;

            case MOSTRAR_REGISTRO:
                alerta = new Alert(Alert.AlertType.INFORMATION);
                alerta.setTitle("Guardado exitoso");
                alerta.setHeaderText("JUGADORES Y PUNTAJE");
                alerta.setContentText(salida);
                alerta.showAndWait();


                break;
        }
    }

    }

    try {
        String palabra = bancoPalabras.elegirAlAzar();
        // aquí inicia la partida con esa palabra
    } catch (IOException e) {
        lblMensaje.setText("No se pudo leer el archivo palabras.txt.");
    }

    try {
        historialPartidas.agregar(registro);
    } catch (IOException e) {
        lblErrorGuardado.setText("No se pudo guardar la partida en historial.txt.");
    }

**/