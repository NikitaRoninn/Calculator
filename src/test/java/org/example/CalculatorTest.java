package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {
    private final Calculator calculator = new Calculator();

    @Test
    void testAdd() {
        double result = calculator.add(2, 3);
        assertEquals(5.0, result, "Додавання працює неправильно");
    }

    @Test
    void testSubtract() {
        double result = calculator.subtract(10, 4);
        assertEquals(6.0, result, "Віднімання працює неправильно");
    }

    @Test
    void testMultiply() {
        double result = calculator.multiply(3, 3);
        assertEquals(9.0, result, "Множення працює неправильно");
    }

    @Test
    void testDivide() {
        double result = calculator.divide(10, 2);
        assertEquals(5.0, result, "Ділення працює неправильно");
    }

    @Test
    void testDivideByZero() {
        ArithmeticException exception = assertThrows(ArithmeticException.class, () -> {
            calculator.divide(5, 0);
        });

        assertEquals("Помилка: Ділення на нуль неможливе.", exception.getMessage());
    }

    @Test
    void testSqrtSuccess(){
        double result = calculator.sqrt(16);
        assertEquals(4.0, result, "Корінь обчислюється неправильно");
    }

    @Test
    void testSqrtNegativeInput() {
        InvalidInputException exception = assertThrows(InvalidInputException.class, () -> {
            calculator.sqrt(-1);
        });

        assertEquals("Помилка: Неможливо обчислити корінь з від'ємного числа.", exception.getMessage());
    }
}