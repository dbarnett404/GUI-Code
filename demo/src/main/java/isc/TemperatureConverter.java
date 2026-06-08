package isc;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * JavaFX temperature converter user interface.
 *
 * <p>Users can enter a numeric temperature and convert between
 * Celsius and Fahrenheit.</p>
 */
public class TemperatureConverter extends Application {

    /**
     * Builds and shows the primary JavaFX window.
     *
     * @param stage primary stage provided by JavaFX
     */
    @Override
    public void start(Stage stage) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/isc/temperature-view.fxml"));
            Scene scene = new Scene(loader.load(), 320, 220);

            stage.setTitle("Temperature Converter");
            stage.setScene(scene);
            stage.show();
        } catch (IOException ex) {
            throw new RuntimeException("Failed to load FXML view: /isc/temperature-view.fxml", ex);
        }
    }
}