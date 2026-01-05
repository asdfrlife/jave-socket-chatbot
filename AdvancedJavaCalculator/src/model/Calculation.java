package model;

public class Calculation<T extends Number> {
    public T a;
    public T b;
    public String operation;
    public double result;

    public Calculation(T a, T b, String operation, double result) {
        this.a = a;
        this.b = b;
        this.operation = operation;
        this.result = result;
    }

    public String toString() {
        return a + " " + operation + " " + b + " = " + result;
    }
}
