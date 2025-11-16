
package javaapplication115;
import java.util.Scanner;

public class JavaApplication115 {

    public static void main(String[] args) {
        // TODO code application logic here
        Scanner input = new Scanner(System.in);
            System.out.println("Enter a, b, c, d, e, f in order: ");
            double a3 = input.nextDouble();
            double b3 = input.nextDouble();
            double c3 = input.nextDouble();
            double d3 = input.nextDouble();
            double e3 = input.nextDouble();
            double f3 = input.nextDouble();

            double determinant = a3 * d3 - b3 * c3;

            if (determinant == 0) {
                System.out.println("The equation has no solution.");
            } else {
                double x3 = (e3 * d3 - b3 * f3) / determinant;
                double y3 = (a3 * f3 - e3 * c3) / determinant;

                System.out.println("x is " + x3 + " and y is " + y3);
    }
    
}
