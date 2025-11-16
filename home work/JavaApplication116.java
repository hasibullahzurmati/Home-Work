
package javaapplication116;
import java.util.Scanner;
public class JavaApplication116 {

    public static void main(String[] args) {
        // TODO code application logic here
        Scanner input = new Scanner(System.in);                                    
        
        System.out.println("enter the length of the side of this hexagon to compute its area:");
        double lengthOfSide = input.nextDouble();
        
        double areaOfHexagon = (6 * Math.pow(lengthOfSide, 2)) / (4 * Math.tan(Math.PI / 6));
        System.out.printf("The area of this hexagon is %.2f\n", areaOfHexagon);
    }
    
}
