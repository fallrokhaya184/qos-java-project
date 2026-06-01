package com.qos.demo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatriceTest {
    
    @Test
    void testAdditionner() {
        Calculatrice calc = new Calculatrice();
        assertEquals(8, calc.additionner(5, 3));
    }
    
    @Test
    void testDiviser() {
        Calculatrice calc = new Calculatrice();
        assertEquals(5, calc.diviser(10, 2));
    }
    
    @Test
    void testDiviserParZero() {
        Calculatrice calc = new Calculatrice();
        assertEquals(0, calc.diviser(10, 0));
    }
    
}