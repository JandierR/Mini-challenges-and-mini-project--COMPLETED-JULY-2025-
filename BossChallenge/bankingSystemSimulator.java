package BossChallenge;

import java.util.InputMismatchException;
import java.util.Scanner;

public class bankingSystemSimulator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double balance;
        System.out.print("Enter your initial account balance: $");
        balance = scanner.nextDouble();

        menuOption(scanner, balance);


    }

    private static void continueProcess(Scanner scanner, double balance) {
        String optionalContinue;
        System.out.println("Would you like to continue (yes/no)?");
        optionalContinue = scanner.next();
        if (optionalContinue.equalsIgnoreCase("Yes")) {
            menuOption(scanner, balance);
        } else if (optionalContinue.equalsIgnoreCase("No")) {
                System.exit(0);
        }else {
            System.out.println("Enter 'yes ' or 'no' ");
        }
    }

    private static void menuOption(Scanner scanner, double balance) {


        do {
        System.out.println("""
                
                *Select what you'd like to do next*
                
                1. Check balance
                
                2. Deposit money
                
                3. Withdraw money
                
                4. Exit""");
            int menu = scanner.nextInt();

            switch (menu) {
                case 1 -> checkBalance(balance);
                case 2 -> balance = depositMoney(scanner, balance);
                case 3 -> balance = withdrawMoney(scanner, balance);
                case 4 -> System.exit(0);
                default -> System.out.println("Invalid value");
            }
            System.out.println();
            continueProcess(scanner, balance);
        } while (true);
    }

    private static void checkBalance(double balance) {
        System.out.printf("Your account balance is = $" + "%.2f%n", balance);
    }
    private static double depositMoney(Scanner scanner, double balance) {

        System.out.print("Enter the amount you'd like to deposit: $");
        double amount;
        while (true) {

        try {
            amount = scanner.nextDouble();
            if (amount > 0) {
                break;
            }else {
                System.out.println("The amount should be a positive number");
            }

        } catch (InputMismatchException e) {
            System.out.println("Invalid input. Please enter a valid number!");
            scanner.next();
        }
        }

        balance += amount;
        System.out.println("Your process was completed successfully. You've deposited = $" + amount);
        return balance;
    }
    private static double withdrawMoney(Scanner scanner, double balance) {
        System.out.print("Enter the amount you'd like to withdraw: $");
        double amount;
        while (true) {

            try {
                amount = scanner.nextDouble();
                if (amount < 0) {
                    System.out.println("Enter a positive number. Try again!");
                } else if (amount <= balance) {
                    break;
                } else {
                    System.out.println("You don't have that enough money! Try again");
                }

            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a valid number!");
                scanner.next();
            }
        }
            balance -= amount;
            System.out.println("Your process was completed successfully. You've withdrawn = $" + amount);

        return balance;
    }
}
