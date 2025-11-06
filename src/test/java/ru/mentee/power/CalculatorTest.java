package ru.mentee.power;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {
        Calculator calc = new Calculator();

        @Test
        void tastyTest () {
            assertEquals(3,calc.add(1,2));
        }
}