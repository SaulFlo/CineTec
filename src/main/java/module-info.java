module org.example.cinetec {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires java.desktop;
    requires atlantafx.base;

    opens org.example.cinetec.controllers.login to javafx.fxml;
    opens org.example.cinetec.controllers.admins to javafx.fxml;
    opens org.example.cinetec.controllers.clientes to javafx.fxml;
    opens org.example.cinetec.models to javafx.base;

    exports org.example.cinetec.app;


}
