module ayudantia.ejercicio.arriendos {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens ayudantia.ejercicio.arriendos to javafx.fxml;
    exports ayudantia.ejercicio.arriendos;

    opens ayudantia.ejercicio.arriendos.controller to javafx.fxml;
    exports ayudantia.ejercicio.arriendos.controller;

    opens ayudantia.ejercicio.arriendos.model to javafx.base;
    opens ayudantia.ejercicio.arriendos.dao to javafx.base;
}
