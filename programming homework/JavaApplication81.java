
package javaapplication81;
import java.util.Scanner;

public class JavaApplication81 {


    public static void main(String[] args) {
        // TODO code application logic here
        Scanner input = new Scanner(System.in);
        
        System.out.println("please enter the lenght");
        double lenght = input.nextDouble();
        System.out.println("please enter the area ");
        double area= input.nextDouble();
        
        
        double volume;
        volume = area*lenght;
        System.out.println("the volume of cylinder is "+volume);
        
    }
    
}
