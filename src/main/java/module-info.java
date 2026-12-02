module com.smarthome {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.smarthome to javafx.fxml;
    exports com.smarthome;
    opens com.smarthome.model to javafx.base;
}
