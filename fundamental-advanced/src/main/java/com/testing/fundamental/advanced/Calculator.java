package com.testing.fundamental.advanced;

public class Calculator {

    public double add(double a, double b){
        return a + b;
    }

    public double substract(double a, double b){
        return a - b;
    }
    public double multiply(double a, double b){
        return a * b;
    }
    public double division(double a, double b){
        if(b == 0){
            throw new IllegalArgumentException("Pjestimi me zero nuk lejohe");
        }
        return a / b;
    }
}
