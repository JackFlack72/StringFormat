package com.pluralsight;

public class FormattingExercise {
    public static void main(String[] args) {
        String name = "Alice";
        int age = 25;
        double gpa = 3.6789;
        String message1 = String.format("Name: %s",name);
        System.out.println(message1);

        String message2 = String.format("Age: %d",age);
        System.out.println(message2);

        String message3 = String.format("GPA: %.2f",gpa);
        System.out.println(message3);

        String message4 = String.format("Name: %s, Age: %d, GPA: %.2f",name,age,gpa);
        System.out.println(message4);

        System.out.printf("Name: %s, Age: %d, GPA: %.2f",name,age,gpa);
    }
}
