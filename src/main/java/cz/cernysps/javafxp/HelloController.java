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
    private int cislo1;
    private char matOperace;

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
            gridPane.add(button, (i - 1) % 3, 1 + (i - 1) / 3);
        }

    }


    @FXML
    private Label displayLabel;

    @FXML
    private GridPane gridPane;

    void onBtnTlacitko(String str) {
        String display = displayLabel.getText();
        if (display.equals("0")) {
            displayLabel.setText(str);
        } else {
            displayLabel.setText(display + str);
        }

    }

    @FXML
    void onBtnOperace(ActionEvent event) {
        cislo1 = Integer.valueOf(displayLabel.getText());
        matOperace = ((Button) event.getSource()).getText().charAt(0);
        displayLabel.setText("0");
    }

    @FXML
    void onBtnSmaz(ActionEvent event) {
        displayLabel.setText("0");
    }

    @FXML
    void onBtnRovnase(ActionEvent event) {
        if (matOperace == '+') {
            int vysledek = cislo1 + Integer.valueOf(displayLabel.getText());
            displayLabel.setText(String.valueOf(vysledek));

        } else if (matOperace == '-') {
            int vysledek = cislo1 - Integer.valueOf(displayLabel.getText());
            displayLabel.setText(String.valueOf(vysledek));
        } else if (matOperace == '*') {
            int vysledek = cislo1 * Integer.valueOf(displayLabel.getText());
            displayLabel.setText(String.valueOf(vysledek));
        } else if (matOperace == '/') {
            int vysledek = cislo1 / Integer.valueOf(displayLabel.getText());
            displayLabel.setText(String.valueOf(vysledek));
        } else if (matOperace == '%') {
            int cislo = cislo1 / Integer.valueOf(displayLabel.getText());
            int vysledek = cislo1 % Integer.valueOf(displayLabel.getText());
            displayLabel.setText(String.valueOf(cislo) + " zb "   +String.valueOf(vysledek));

        }
    }
}

