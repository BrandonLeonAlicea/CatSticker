module com.example.catsticker {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.catsticker to javafx.fxml;
    exports com.example.catsticker;
}