package controlflow;

import java.util.Scanner;

public class IfElsePractice {
    public static void main(String[] args) {
        // System.out.println("Please enter your salary: ");
        // Scanner input = new Scanner(System.in);
        // IF ELSE
        // int age;
        // System.out.println("Please enter your age");
        // age = input.nextInt();
        // if (age > 13)
        //     System.out.println("You are eligible");
        // else
        //     System.out.println("Sorry you are too young to register");


        // IF-ELSE, ELSE IF
        // int salary = input.nextInt();
        // if (salary < 4000) {
        //     System.out.println("You are a low income earner");
        // }
        // else if (salary < 6000) {
        //     System.out.println("You are a mid income earner");
        // }
        // else
        //     System.out.println("You earn high");

        // NESTED IF
        // System.out.println("Please enter your age: ");
        // Scanner input = new Scanner(System.in);
        // int age = input.nextInt();
        // if (age > 0) {
        //     if (age > 18) {
        //         System.out.println("Welcome to Twitter");
        //     }
        //     else
        //         System.out.println("You are not eligible to register");
        // }
        // else
        //     System.out.println("Invalid value for age");

        // IF ELSE STATEMENTS WITH CONDITION
        System.out.println("Please enter value for X: ");
        Scanner input = new Scanner(System.in);
        int x = input.nextInt();
        System.out.println("Please enter value for Y: ");
        int y = input.nextInt();
        if (x == 7 && y == 9) {
            System.out.println("X is equal to 7 and Y is equal to 9");
        }
        else if (x == 7 || y == 9) {
            System.out.println("Either X is equal to 7 or Y is equal to 9");
        }
        else {
            System.out.println("X is not equal to 7 and Y is not equal to 9");
        }
    }
}
