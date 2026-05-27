package demo;

import java.util.Scanner;

public class input {
    int number1;
    int number2;
    int sum;
    public void getInput() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter first number: ");
        number1 = scanner.nextInt();
        System.out.print("Enter second number: ");
        number2 = scanner.nextInt();
        // scanner.close();
    }
    public void calculateSum() {
        sum = number1 + number2;
    }
    public void displayResult() {
        System.out.println("The sum of " + number1 + " and " + number2 + " is: " + sum);
    }
}
