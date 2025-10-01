package com.example.tictactoe_s25515;

import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.regex.Pattern;

public class menuController {

    @FXML
    Button startFriend;
    @FXML
    private void playFriend() throws IOException {
        Stage stage;
        stage=(Stage)startFriend.getScene().getWindow();
        FXMLLoader fxmlLoader = new FXMLLoader(TicTacToe.class.getResource("TTT-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        TTTController controller=fxmlLoader.getController();
        scene.setOnKeyPressed(new EventHandler<KeyEvent>() {
            @Override
            public void handle(KeyEvent keyEvent) {
                switch (keyEvent.getCode()){
                    case NUMPAD1 -> controller.setSymbol(controller.buttons.get(0));
                    case NUMPAD2 -> controller.setSymbol(controller.buttons.get(1));
                    case NUMPAD3 -> controller.setSymbol(controller.buttons.get(2));
                    case NUMPAD4 -> controller.setSymbol(controller.buttons.get(3));
                    case NUMPAD5 -> controller.setSymbol(controller.buttons.get(4));
                    case NUMPAD6 -> controller.setSymbol(controller.buttons.get(5));
                    case NUMPAD7 -> controller.setSymbol(controller.buttons.get(6));
                    case NUMPAD8 -> controller.setSymbol(controller.buttons.get(7));
                    case NUMPAD9 -> controller.setSymbol(controller.buttons.get(8));
                }
            }
        });
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }
}
