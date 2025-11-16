
package javaapplication113;
import java.util.Scanner;
public class JavaApplication113 {

    public static void main(String[] args) {
        // TODO code application logic here
        Scanner input = new Scanner(System.in);
        
            System.out.println("Enter a number for the x^2 multiple: ");
            double a = input.nextDouble();
             
            System.out.println("Enter a number for the x multiple: ");
            double b = input.nextDouble();
             
            System.out.println("Enter a number for the constant: ");
            double c = input.nextDouble();
             
            double x1 = (-b + Math.sqrt(b * b - 4 * a * c))/(2 * a);
             
            double x2 = (-b - Math.sqrt(b * b - 4 * a * c))/(2 * a);
            
            if ((b * b - 4 * a * c) == 0)
                System.out.println("the solution is " + x1);
            else if ((b * b - 4 * a * c) > 0) {
                System.out.println("The first solution for x is " + x1);
                System.out.println("The second solution for x is " + x2);
            }
            else if((b * b - 4 * a * c) < 0)
                System.out.println("the equation doesnt have real solution!");
    }
    
}
