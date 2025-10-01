package com.example.tictactoe_s25515;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import java.util.ArrayList;
import java.util.Arrays;


public class TTTController {
    @FXML
    private Label tttLabel;

    @FXML
    private AnchorPane anchor;

    @FXML
    GridPane gridPane;

    @FXML
    private Button button1;

    @FXML
    private Button button2;

    @FXML
    private Button button3;

    @FXML
    private Button button4;

    @FXML
    private Button button5;

    @FXML
    private Button button6;

    @FXML
    private Button button7;

    @FXML
    private Button button8;

    @FXML
    private Button button9;

    Button btn= new Button("");

    private boolean turn=true;//true=circle, false=cross

    int rnds=0;

    ArrayList<Button> buttons;

    public void initialize(){
        buttons=new ArrayList<>(Arrays.asList(button1,button2,button3,button4,button5,button6,button7,button8,button9));
        buttons.forEach(button -> button.setFocusTraversable(false));

        btn.setPrefSize(300,300);
        btn.setStyle("-fx-font: 48 arial;");
        btn.setVisible(false);

        AnchorPane.setRightAnchor(btn,150d);
        AnchorPane.setTopAnchor(btn,50d);
        anchor.getChildren().add(btn);
    }
    @FXML
    private void setSymbol(ActionEvent event){
        Button buttn = (Button) event.getSource();

        if (turn){
                buttn.setGraphic(new ImageView("file:circle.png"));
                buttn.setText("O");
                buttn.setDisable(true);
                turn = false;
        }else{
                buttn.setGraphic(new ImageView("file:cross.png"));
                buttn.setText("X");
                buttn.setDisable(true);
                turn = true;
        }
        checkIfWon();
        rnds++;
    }

    public void setSymbol(Button button){
        if (turn){
            if (!button.isDisable()) {
                button.setGraphic(new ImageView("file:circle.png"));
                button.setText("O");
                button.setDisable(true);
                turn = false;
                checkIfWon();
                rnds++;
            }
        }else{
            if(!button.isDisable()) {
                button.setGraphic(new ImageView("file:cross.png"));
                button.setText("X");
                button.setDisable(true);
                turn = true;
                checkIfWon();
                rnds++;
            }
        }
    }

    private void checkIfWon(){
        for (int i = 0; i < 8; i++) {
            String win = switch (i) {
                case 0 -> button1.getText() + button5.getText() + button9.getText();
                case 1 -> button3.getText() + button5.getText() + button7.getText();
                case 2 -> button1.getText() + button2.getText() + button3.getText();
                case 3 -> button4.getText() + button5.getText() + button6.getText();
                case 4 -> button7.getText() + button8.getText() + button9.getText();
                case 5 -> button1.getText() + button4.getText() + button7.getText();
                case 6 -> button2.getText() + button5.getText() + button8.getText();
                case 7 -> button3.getText() + button6.getText() + button9.getText();
                default -> null;
            };

            if (win.equals("OOO")) {
                tttLabel.setText("O WON!");
                gameOver();
                btn.setText("O");
            } else if (win.equals("XXX")) {
                tttLabel.setText("X WON!");
                gameOver();
                btn.setText("X");
            } else if(rnds == 8&&i==7) {
                tttLabel.setText("DRAW!");
                gameOver();
                btn.setText("=");
            }
        }
    }
    private void gameOver(){
        buttons.forEach(button -> button.setDisable(true));
        rnds=0;
        turn=true;
        btn.setVisible(true);
        gridPane.setVisible(false);
        buttonHover();
    }

    @FXML
    private void restart(){
        buttons.forEach(this::remove);
        tttLabel.setText("Tic-Tac-Toe");
        rnds=0;
        turn=true;
        btn.setVisible(false);
        gridPane.setVisible(true);
    }
    private void remove(Button button){
        button.setDisable(false);
        button.setGraphic(null);
        button.setText("");
    }
    private void buttonHover(){
        btn.setOnMouseEntered(mouseEvent -> {
            gridPane.setVisible(true);
            btn.setOpacity(0);
        });

        btn.setOnMouseExited(mouseEvent -> {
            gridPane.setVisible(false);
            btn.setOpacity(1);
        });
    }
}