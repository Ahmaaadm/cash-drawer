module com.example.cashdrawer {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens com.example.cashdrawer to javafx.fxml;
    exports com.example.cashdrawer;
}