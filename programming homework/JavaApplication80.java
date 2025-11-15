
package javaapplication80;
import java.util.Scanner;
public class JavaApplication80 {

    
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner input = new Scanner(System.in);
        System.out.println("plese enter the kilogram");
        double kilogram = input.nextDouble();
        double gram;
        gram =  1/1000d*kilogram;
        System.out.println("the gram is"+gram);
         
    }
    
}
