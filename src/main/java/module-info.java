
module com.example.miniprojetgestionacademique {

    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires javafx.graphics;

    // autoriser JavaFX à accéder aux controllers
    opens com.example.miniprojetgestionacademique.controller to javafx.fxml;
    opens com.example.miniprojetgestionacademique.model to javafx.base;

    // autoriser JavaFX à accéder à Main (Application)
    exports com.example.miniprojetgestionacademique.application;
    opens com.example.miniprojetgestionacademique.application to javafx.graphics;
}
