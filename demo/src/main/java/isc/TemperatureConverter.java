package isc;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.geometry.Insets;
import javafx.stage.Stage;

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
        Label promptLabel = new Label("Enter Temperature:");
        TextField inputField = new TextField();
        inputField.setPromptText("Example: 25");

        Button toFahrenheitButton = new Button("Convert to Fahrenheit");
        Button toCelsiusButton = new Button("Convert to Celsius");
        Label resultLabel = new Label("Result will appear here");

        toFahrenheitButton.setOnAction(event -> {
            Double value = parseInput(inputField, resultLabel);
            if (value == null) {
                return;
            }

            double fahrenheit = (value * 9 / 5) + 32;
            resultLabel.setText(String.format("Fahrenheit: %.2f", fahrenheit));
        });

        toCelsiusButton.setOnAction(event -> {
            Double value = parseInput(inputField, resultLabel);
            if (value == null) {
                return;
            }

            double celsius = (value - 32) * 5 / 9;
            resultLabel.setText(String.format("Celsius: %.2f", celsius));
        });

        VBox root = new VBox(10, promptLabel, inputField, toFahrenheitButton, toCelsiusButton, resultLabel);
        root.setPadding(new Insets(15));

        Scene scene = new Scene(root, 320, 220);
        stage.setTitle("Temperature Converter");
        stage.setScene(scene);
        stage.show();
    }

    private Double parseInput(TextField inputField, Label resultLabel) {
        String text = inputField.getText();
        if (text == null || text.isBlank()) {
            resultLabel.setText("Please enter a number.");
            return null;
        }

        try {
            return Double.parseDouble(text.trim());
        } catch (NumberFormatException ex) {
            resultLabel.setText("Invalid number. Try again.");
            return null;
        }
    }
}