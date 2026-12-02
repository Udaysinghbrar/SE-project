module com.example.javaprojecttailoer {
    requires javafx.controls;
    requires javafx.fxml;

    requires com.dlsc.formsfx;
    requires java.sql;
    requires mysql.connector.j;
    requires java.rmi;
    requires java.mail;
    requires java.desktop;
    requires java.activation;
    opens com.example.javaprojecttailoer to javafx.fxml;
    exports com.example.javaprojecttailoer;
    exports com.example.javaprojecttailoer.taioler;
    opens com.example.javaprojecttailoer.taioler to javafx.fxml;
}
