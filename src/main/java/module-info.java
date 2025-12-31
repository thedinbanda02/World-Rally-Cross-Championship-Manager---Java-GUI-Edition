module com.example.rallycrossinterface {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.rallycrossinterface to javafx.fxml;
    exports com.example.rallycrossinterface;
}