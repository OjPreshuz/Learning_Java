package methods;

public class MethodDemo {
     public static void main(String[] args) {
        MethodDemo md = new MethodDemo();
      //   int result = md.addNumbers(10, 24);
      //   System.out.println("The sum is: " + result);
      md.diffParameters("Hello", 10, 3.14f);
     }
    public int addNumbers(int a, int b) {
        int sum = a + b;
        return sum;
      }
      public void diffParameters(String s, int a, float f) {
         System.out.println( s);
         System.out.println( a);
         System.out.println( f);
      }

}
