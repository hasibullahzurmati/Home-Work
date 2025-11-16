
  package javaapplication97;
  import java.util.Scanner;


public class JavaApplication97 {

    public static void main(String[] args) {
        // TODO code application logic here
        Scanner input = new Scanner(System.in);
          System.out.println("Enter v");
        double v = input.nextDouble();
        System.out.println("Enter the a");
        double a = input.nextDouble();
        double length = (v*v/2*a);
        System.out.println("the length of runway is "+length);
    }
    
}
