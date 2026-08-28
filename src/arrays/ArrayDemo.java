package arrays;

public class ArrayDemo {
    public static void main(String[] args) {
        // Declare and initialize an array of integers
        int [] numbers = {10, 20, 20, 40, 50};
        String [] names = {"Alice", "Bob", "Charlie", "David", "Eve"};

        // Access and print elements of the array
        // System.out.println("First element: " + numbers[0]);
        // System.out.println("Second element: " + numbers[1]);
        // System.out.println("Third element: " + numbers[2]);
        // System.out.println("Fourth element: " + numbers[3]);
        // System.out.println("Fifth element: " + numbers[4]);
        // System.out.println("My array length is: " + numbers.length);

        // Print names
        // System.out.println("Names:");
        // for (int i = 0; i < names.length; i++) {
        //     System.out.println("Index " + i + ": " + names[i]);
        // }

        // for loops with array
        int [] numb = {10, 20, 30, 40, 50};
        System.out.println("My array length is: " + numb.length);
        for (int i = 0; i < numb.length; i ++) {
            System.out.println("Index " + i + ": " + numb[i]);
        }
    }
}

