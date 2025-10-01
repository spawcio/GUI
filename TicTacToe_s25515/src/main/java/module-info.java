module com.example.tictactoe_s25515 {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;


    opens com.example.tictactoe_s25515 to javafx.fxml;
    exports com.example.tictactoe_s25515;
}