
package com.demo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatriceTest {

    private final Calculatrice calculatrice =
            new Calculatrice();

    @Test
    void testAddition() {
        assertEquals(15, calculatrice.addition(10, 5));
    }

    @Test
    void testSoustraction() {
        assertEquals(5, calculatrice.soustraction(10, 5));
    }

    @Test
    void testMultiplication() {
        assertEquals(50, calculatrice.multiplication(10, 5));
    }

    @Test
    void testDivision() {
        assertEquals(2.0, calculatrice.division(10, 5));
    }

    @Test
    void testDivisionParZero() {
        assertThrows(
                IllegalArgumentException.class,
                () -> calculatrice.division(10, 0)
        );
    }
}
