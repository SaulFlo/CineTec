module org.example.cinetec {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires java.desktop;

    opens org.example.cinetec to javafx.fxml;
    opens org.example.cinetec.controllers.login to javafx.fxml;

    exports org.example.cinetec;
    exports org.example.cinetec.app;
}
