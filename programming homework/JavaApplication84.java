
package javaapplication84;
import java.util.Scanner;

public class JavaApplication84 {

    public static void main(String[] args) {
        // TODO code application logic here
        Scanner input = new Scanner(System.in);
        System.out.println("please enter the feet");
        double feet = input.nextDouble();
        double meter;
        meter = 3/10d*feet;
        System.out.println("the feet to meter is "+meter);
    }
    
}
