package org.example;
import java.util.InputMismatchException;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            Calculator calculator = new Calculator();
            System.out.println("Вітаємо у калькуляторі!");
            System.out.println("Доступні операції: +, -, *, /, sqrt");
            System.out.print("Введіть операцію: ");
            String operation = scanner.next();

            double result = 0;

            if (operation.equals("sqrt")) {
                System.out.print("Введіть число: ");
                double num = scanner.nextDouble();
                result = calculator.sqrt(num);

            } else {
                System.out.print("Введіть перше число: ");
                double num1 = scanner.nextDouble();

                System.out.print("Введіть друге число: ");
                double num2 = scanner.nextDouble();

                switch (operation) {
                    case "+":
                        result = calculator.add(num1, num2);
                        break;
                    case "-":
                        result = calculator.subtract(num1, num2);
                        break;
                    case "*":
                        result = calculator.multiply(num1, num2);
                        break;
                    case "/":
                        result = calculator.divide(num1, num2);
                        break;
                    default:
                        System.out.println("Невідома операція.");
                        return;
                }
            }

            System.out.println("Результат: " + result);

        } catch (ArithmeticException e) {
            System.err.println("Арифметична помилка: " + e.getMessage());
        } catch (InvalidInputException e) {
            System.err.println("Помилка вхідних даних: " + e.getMessage());
        } catch (InputMismatchException e) {
            System.err.println("Помилка: Ви ввели не число!");
        } catch (Exception e) {
            System.err.println("Інша помилка: " + e.getMessage());
        } finally {
            System.out.println("--- Обробку запиту завершено ---");
        }
    }
}