package arrays;

public class MultiDimensionalArray {
    public static void main (String[] args) {
        int [][] multidimensionalArray = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        // System.out.println("Element at [0][0]: " + multidimensionalArray[0][0]);
        // System.out.println("Element at [2][1]: " + multidimensionalArray[2][1]);

        // creating a 2D array with specified size
        String [][] array3d = new String[3][3];
        array3d  [0][0] = "A";
        array3d  [0][1] = "B";
        array3d  [0][2] = "C";
        array3d  [1][0] = "D";
        array3d  [1][1] = "E";
        array3d  [1][2] = "F";
        array3d  [2][0] = "G";
        array3d  [2][1] = "H";
        array3d  [2][2] = "I";

        // printing the 3D array
        System.out.println("Element at [1][2]: " + array3d[1][2]);
    }
}
