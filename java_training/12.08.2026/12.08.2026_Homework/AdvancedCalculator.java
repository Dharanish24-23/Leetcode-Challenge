package day4;

class Calculator {

    int add(int a, int b) {
        return a + b;
    }

    int subtract(int a, int b) {
        return a - b;
    }
}

public class AdvancedCalculator extends Calculator {

    int multiply(int a, int b) {
        return a * b;
    }

    double divide(int a, int b) {
        return (double) a / b;
    }

    public static void main(String[] args) {

        AdvancedCalculator calculator =
                new AdvancedCalculator();

        System.out.println("Addition: "
                + calculator.add(20, 10));

        System.out.println("Subtraction: "
                + calculator.subtract(20, 10));

        System.out.println("Multiplication: "
                + calculator.multiply(20, 10));

        System.out.println("Division: "
                + calculator.divide(20, 10));
    }
}