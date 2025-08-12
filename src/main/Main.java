package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Prompt the user to enter theIR AGE
        System.out.print("Enter your age: ");
        double age = scanner.nextDouble();

        // Calculate the total cost
        double yearsLeft = 100 - age;
        System.out.println("How many years until you are 100: " + yearsLeft);
    }
}