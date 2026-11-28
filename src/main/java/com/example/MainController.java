package com.example;

import javafx.application.Platform;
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
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("Néjvegy");
        alert.setHeaderText("Triangle névjegye");
        alert.setContentText("Triangle\nVerzió: 0.9\n" + 
        "Copyright (c) 2026, Sallai András\n"+
        "Szerző: Sallai András\nLicenc: MIT licenc");
        alert.initOwner(App.currentStage);
        alert.show();
    }

    @FXML
    void onClickCalcButton(ActionEvent event) {
        String baserStr = baseField.getText();
        String heightStr = heightField.getText();

        boolean isGoodInput = true;

        if(baserStr.isEmpty() || heightStr.isEmpty()) {
            isGoodInput = false;
        }

        if(!baserStr.matches("[0-9.]+") || !heightStr.matches("[0-9.]+")) {
            isGoodInput = false;
        }

        double base = -1;
        double height = -1;
        if(isGoodInput) {
            base = Double.parseDouble(baserStr);
            height = Double.parseDouble(heightStr);
            
            if(base <= 0 || height <= 0) {
                isGoodInput = false;
            }
        }

        if(isGoodInput) {
            double area = base * height / 2;
            areaFiled.setText(Double.toString(area));
        }else {
            System.err.println("Hiba! A bemenet helytelen!");
            Alert alert = new Alert(AlertType.WARNING);
            alert.setTitle("Hiba");
            alert.setHeaderText("Beviteli hiba");
            alert.setContentText("Az alap vagy a magasság helytelen!");
            alert.initOwner(App.currentStage);
            alert.show();
        }
    }

    @FXML
    void onClickExitButton(ActionEvent event) {
        Platform.exit();
    }

    @FXML
    void onClickResetButton(ActionEvent event) {
        baseField.clear();
        heightField.clear();
        areaFiled.clear();
    }

}
