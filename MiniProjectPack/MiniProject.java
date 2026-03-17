package MiniProjectPack;

import java.util.Scanner;

public class MiniProject {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("""
        Enter two numbers separately.
        Begin with the first number: """);
        double firstNumber = scanner.nextDouble();
        System.out.print("Now the second number: ");
        double secondNumber = scanner.nextDouble();

        int menu;

            System.out.println("""
    What do you want to do with these numbers?
    1. Sum
    2. Subtract
    3. Multiply
    4. Divide""");

        menu = scanner.nextInt();

        switch (menu) {

            case 1 -> sum(firstNumber, secondNumber);

            case 2 -> subtract(firstNumber, secondNumber);

            case 3 -> multiply(firstNumber, secondNumber);

            case 4 -> divide(firstNumber, secondNumber);

            default -> System.out.println("Invalid value");

        }
    }

    private static void sum(double firstNumber, double secondNumber) {
        double result = firstNumber + secondNumber;
        System.out.println("Result = " + result);
    }
    private static void subtract(double firstNumber, double secondNumber) {
        double result = firstNumber - secondNumber;
        System.out.println("Result = " + result);
    }
    private static void multiply(double firstNumber, double secondNumber) {
        double result = firstNumber * secondNumber;
        System.out.println("Result = " + result);
    }
    private static void divide(double firstNumber, double secondNumber) {
        double result = firstNumber / secondNumber;
        System.out.println("Result = " + result);
    }
}
