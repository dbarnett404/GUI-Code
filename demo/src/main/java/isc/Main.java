package isc;

import javafx.application.Application;

/**
 * Application entry point.
 *
 * <p>This class starts the JavaFX runtime and launches the
 * {@link TemperatureConverter} UI.</p>
 */
public class Main {
    /**
     * Launches the JavaFX application.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        Application.launch(TemperatureConverter.class, args);
    }
}