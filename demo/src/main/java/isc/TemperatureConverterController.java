package isc;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

/**
 * Controller for the temperature conversion FXML view.
 */
public class TemperatureConverterController {

    @FXML
    private TextField inputField;

    @FXML
    private Label resultLabel;

    @FXML
    private void handleToFahrenheit() {
        Double value = parseInput();
        if (value == null) {
            return;
        }

        double fahrenheit = (value * 9 / 5) + 32;
        resultLabel.setText(String.format("Fahrenheit: %.2f", fahrenheit));
    }

    @FXML
    private void handleToCelsius() {
        Double value = parseInput();
        if (value == null) {
            return;
        }

        double celsius = (value - 32) * 5 / 9;
        resultLabel.setText(String.format("Celsius: %.2f", celsius));
    }

    private Double parseInput() {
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
