/**
 * Calculator implementation using functional interfaces.
 */
public class Calculator_using_Interfaces {
    @FunctionalInterface
    interface MathOperation {
        double compute(double a, double b);
    }

    public static void main(String[] args) {
        MathOperation add = Double::sum;
        MathOperation subtract = (a, b) -> a - b;
        MathOperation multiply = (a, b) -> a * b;
        MathOperation divide = (a, b) -> {
            if (b == 0) {
                throw new ArithmeticException("Cannot divide by zero");
            }
            return a / b;
        };

        double x = 24.0;
        double y = 6.0;
        System.out.println("Add      : " + add.compute(x, y));
        System.out.println("Subtract : " + subtract.compute(x, y));
        System.out.println("Multiply : " + multiply.compute(x, y));
        System.out.println("Divide   : " + divide.compute(x, y));
    }
}
