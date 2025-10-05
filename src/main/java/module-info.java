module com.example.gamestorefx {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.gamestorefx to javafx.fxml;
    exports com.example.gamestorefx;
}