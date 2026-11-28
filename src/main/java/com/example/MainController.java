package com.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;

public class MainController {

    @FXML
    private TextField areaFiled;

    @FXML
    private TextField baseField;

    @FXML
    private TextField heightField;

    @FXML
    void onClickAboutButton(ActionEvent event) {

    }

    @FXML
    void onClickCalcButton(ActionEvent event) {
        String baserStr = baseField.getText();
        String heightStr = heightField.getText();

        if(!baserStr.isEmpty() && !heightStr.isEmpty()) {
            double base = Double.parseDouble(baserStr);
            double heihgt = Double.parseDouble(heightStr);

            double area = base * heihgt / 2;

            areaFiled.setText(Double.toString(area));
        }else {
            System.err.println("Hiba! A bemenet helytelen!");
            Alert alert = new Alert(AlertType.WARNING);
            alert.setTitle("Hiba");
            alert.setHeaderText("Beviteli hiba");
            alert.setContentText("Az alap vagy a magasság helytelen!");
            alert.show();
        }
    }

    @FXML
    void onClickExitButton(ActionEvent event) {

    }

    @FXML
    void onClickResetButton(ActionEvent event) {
        baseField.clear();
        heightField.clear();
        areaFiled.clear();
    }

}
