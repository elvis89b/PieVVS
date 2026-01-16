package com.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;


public class TestRoata {
    @Test
    public void testCalculeazaArie() {
        Roata r = new Roata(2);        
        double rezultat = r.calculeazaArie();
        double expected = 3.14 * 3.14 * 2;
        Assertions.assertEquals(expected, rezultat, 0.0001);  
    }
}