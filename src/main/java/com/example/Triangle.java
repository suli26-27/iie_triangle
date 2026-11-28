package com.example;

public class Triangle {
    private double base;
    private double height;
    private double area;

    public Triangle() {}

    public Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    public void calcArea() {
        area = base * height / 2;
    }

    public boolean isValidNumber() {
        if(base <= 0 || height <= 0) {
            return false;
        }
        return true;
    }    

    public double getBase() {
        return base;
    }
    public void setBase(double base) {
        this.base = base;
    }
    public double getHeight() {
        return height;
    }
    public void setHeight(double height) {
        this.height = height;
    }
    public double getArea() {
        return area;
    }
    public void setArea(double area) {
        this.area = area;
    }
    
}
