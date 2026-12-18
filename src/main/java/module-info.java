module com.agarcia.minijuegos {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.kordamp.bootstrapfx.core;

    opens com.agarcia.minijuegos to javafx.fxml;
    exports com.agarcia.minijuegos;
}