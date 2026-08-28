package controlflow;

import java.util.Scanner;

public class SwitchCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Please enter value for X: ");
        int x = input.nextInt();
        System.out.println("Please enter value for Y: ");
        int y = input.nextInt();
        System.out.println("Please choose your operation: 1-Add, 2-Subtract, 3-Multiply, 4-Divide: ");
        int choice =  input.nextInt();
        // if (choice == 1) {
        //     System.out.println("The sum of x and y is: " + (x + y));
        // }
        // else if (choice == 2) {
        //     System.out.println("The difference of x and y is: " + (x - y));
        // }
        // else if (choice == 3) {
        //     System.out.println("The product of x and y is: " + (x * y));
        // }
        // else if (choice == 4) {
        //     System.out.println("The quotient of x and y is: " + (x / y));
        // }
        // else {
        //     System.out.println("Invalid choice");  
        // }
        switch (choice) {
            case 1:
                System.out.println("The sum of x and y is: " + (x + y));
                break;
            case 2:
                System.out.println("The difference of x and y is: " + (x - y));
                break;
            case 3:
                System.out.println("The product of x and y is: " + (x * y));
                break;
            case 4:
                System.out.println("The quotient of x and y is: " + (x / y));
                break;
            default:
                System.out.println("Invalid choice");
        }
    }
}
