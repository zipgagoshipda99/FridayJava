module com.example.memoapp {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.memoapp to javafx.fxml;
    exports com.example.memoapp;
}