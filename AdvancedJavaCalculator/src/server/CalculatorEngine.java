package server;

public class CalculatorEngine {
    public static double calculate(double a, double b, String op) {
        switch (op) {
            case "+": return a + b;
            case "-": return a - b;
            case "*": return a * b;
            case "/": return b != 0 ? a / b : 0;
            default: throw new IllegalArgumentException("Invalid operation");
        }
    }
}
