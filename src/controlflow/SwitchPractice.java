package controlflow;

import java.util.Scanner;

public class SwitchPractice {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Please enter a value between 1 & 5: ");
        int grade = input.nextInt();
        switch (grade) {
            case 1:
                System.out.println("You have entered 1");
                break;
            case 2:
                System.out.println("You have entered 2");
                break;
            case 3:
                System.out.println("You have entered 3");
                break;
            case 4:
                System.out.println("You have entered 4");
                break;
            case 5:
                System.out.println("You have entered 5");
                break;
            default:
                System.out.println("Invalid input");
        }
    }     


}
