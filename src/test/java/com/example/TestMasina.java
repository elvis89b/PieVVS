package com.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.util.*;

public class TestMasina {
    @Test
    public void testCalculeazaArieTotala() {
        List<Roata> roti = new ArrayList<>();
        roti.add(new Roata(1));
        roti.add(new Roata(2));
        roti.add(new Roata(3));
        roti.add(new Roata(4));

        Masina masina = new Masina("Dacia", roti);

        double arieTotala = masina.calculeazaArieTotala();

        double expected =
                3.14 * 3.14 * 1 +
                3.14 * 3.14 * 2 +
                3.14 * 3.14 * 3 +
                3.14 * 3.14 * 4;

        Assertions.assertEquals(expected, arieTotala);
    }
}