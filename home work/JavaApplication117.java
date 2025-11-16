
package javaapplication117;
import java.util.Scanner;

public class JavaApplication117 {

   
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of sides: ");
        int numOfSides = input.nextInt();

        System.out.print("Enter the length of one side: ");
        double sidesOfRegular = input.nextDouble();

        double areaOfRegular = (numOfSides * Math.pow(sidesOfRegular, 2)) / (4 * Math.tan(Math.PI / numOfSides));

        System.out.printf("The area of the polygon is %.4f%n", areaOfRegular);
    }
    
}
