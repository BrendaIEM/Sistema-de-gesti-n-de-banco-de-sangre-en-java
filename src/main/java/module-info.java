module com.mycompany.bancosangrefx {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.base;

    opens com.mycompany.bancosangrefx to javafx.fxml;
    exports com.mycompany.bancosangrefx;
}
