package com.pluralsight;

import java.util.Scanner;

public class ScannerString {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("What is your full name? ");
        String fullName = scanner.nextLine();

        System.out.println("How old are you? ");
        int userAge = scanner.nextInt();

        System.out.println("How tall are you in meters? ");
        double userHeight = scanner.nextDouble();

        System.out.println("true or false: Do you like java? ");
        boolean trueFalseJava = scanner.nextBoolean();

        System.out.println(String.format("Your full name is %s and you are %d years old. You are %f meters tall and it is %b that you like java.",fullName, userAge, userHeight, trueFalseJava));
    }
}
