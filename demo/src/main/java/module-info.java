module isc.demo {
    requires javafx.controls;
    requires javafx.fxml;

    exports isc;
    opens isc to javafx.fxml;
}
