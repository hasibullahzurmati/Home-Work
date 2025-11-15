

package javaapplication64;
import java.util.Scanner;
public class JavaApplication64 {

    public static void main(String[] args) {
        // 
        Scanner input = new Scanner(System.in);
       
        System.out.println("please enter the kilogram");
        double kilogram = input.nextDouble();
        double pounds = kilogram*2.2;
        System.out.println("the pounds is"+pounds);
       
    }
    
}
