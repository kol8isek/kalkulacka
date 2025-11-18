package cz.cernysps.javafxp;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;

import java.net.URL;
import java.util.ResourceBundle;

public class HelloController implements Initializable {
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        for (int i = 1; i <= 9; i++) {
            Button button = new Button(String.valueOf(i));
            button.setPrefHeight(30);
            button.setPrefWidth(30);
            button.setOnAction(new EventHandler<ActionEvent>() {
                @Override
                public void handle(ActionEvent e) {
                    String str = ((Button) e.getSource()).getText();
                    onBtnTlacitko(str);
                }
            });
            gridPane.add(button, (i - 1) % 3, (i - 1) / 3);
        }
    }


    @FXML
    private Label displayLabel;

    @FXML
    private GridPane gridPane;

    void onBtnTlacitko(String str){

    }

}

