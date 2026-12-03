/** Inicializa la interfaz gráfica para Hangman */
package co.edu.univalle.poe.mvc;

import co.edu.univalle.poe.mvc.controller.HangmanController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;


public class HangmanApplication extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(
                HangmanApplication.class.getResource("view/hangman-view.fxml")
        );

        Parent root = fxmlLoader.load();
        Scene scene = new Scene(root);

        scene.getStylesheets().add(
                Objects.requireNonNull(
                        HangmanApplication.class.getResource("view/hangman.css")
                ).toExternalForm()
        );

        HangmanController controller = fxmlLoader.getController();
        controller.registrarTeclado(scene);

        stage.setTitle("Hangman · El ahorcado");
        stage.setScene(scene);
        stage.show();
    }
}