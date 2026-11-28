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
        // alert.initOwner(App.currentStage);
        alert.show();
    }

    @FXML
    void onClickCalcButton(ActionEvent event) {
        TriangleDto triangleDto = getData();

        boolean isGoodInput = true;
        isGoodInput = isNotEmpty(triangleDto);
        isGoodInput = isNumber(triangleDto);

        Triangle triangle = new Triangle();
        if(isGoodInput) {
            triangle = new Triangle(
                Double.parseDouble(triangleDto.baseStr),
                Double.parseDouble(triangleDto.heightStr)
            );

            if(triangle.isValidNumber() ){
                triangle.calcArea();
            }else {
                isGoodInput = false;
            }         
        }        
        showResult(isGoodInput, triangle.getArea());

    }

    private TriangleDto getData() {
        TriangleDto triangleDto = new TriangleDto();
        triangleDto.baseStr = baseField.getText();
        triangleDto.heightStr = heightField.getText();
        return triangleDto;
    }

    private boolean isNotEmpty(TriangleDto triangleDto) {
        if(triangleDto.baseStr.isEmpty() || triangleDto.heightStr.isEmpty()) {
            return false;
        }
        return true;
    }

    private boolean isNumber(TriangleDto triangleDto) {
        if(!triangleDto.baseStr.matches("[0-9.]+") || 
            !triangleDto.heightStr.matches("[0-9.]+")) {
            return false;
        }
        return true;
    }

    private void showResult(boolean isGoodInput, double area) {
        if(isGoodInput) {            
            areaFiled.setText(Double.toString(area));
        }else {
            showInputError();
        }        
    }

    private double calcTriangleArea(double base, double height) {
        return base * height / 2;
    }

    private void showInputError() {
        System.err.println("Hiba! A bemenet helytelen!");
        Alert alert = new Alert(AlertType.WARNING);
        alert.setTitle("Hiba");
        alert.setHeaderText("Beviteli hiba");
        alert.setContentText("Az alap vagy a magasság helytelen!");
        alert.initOwner(App.currentStage);
        alert.show();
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
