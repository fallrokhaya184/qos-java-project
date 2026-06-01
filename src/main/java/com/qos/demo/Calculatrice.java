package com.qos.demo;

public class Calculatrice {
    
    public int additionner(int a, int b) {
        return a + b;
    }
    
    public int diviser(int a, int b) {
        if (b == 0) {
            return 0;
        }
        return a / b;
    }
    
}