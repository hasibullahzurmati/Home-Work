
package javaapplication101;
import java.util.Scanner;
public class JavaApplication101 {

    public static void main(String[] args) {
        // TODO code application logic here
         Scanner input = new Scanner(System.in);
        System.out.println("Enter the water in the killogram");
        double water = input.nextDouble();
        System.out.println("Enter the initial tempture ");
        double inital = input.nextDouble();
        System.out.println("Enter the final tempture ");
        double finLl = input.nextDouble();
        double enrge = water*(inital-finLl)*4184;
        System.out.println(enrge);
    }
    
}
