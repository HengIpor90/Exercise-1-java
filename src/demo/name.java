package demo;

import java.util.Scanner;

public class name {
    public void sayName() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        System.out.println("Hello, Nice to meet you, " + name + "!");
        // scanner.close();
    }
}