
package javaapplication66;
import java.util.Scanner;
public class JavaApplication66 {

  
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner input = new Scanner(System.in);
        System.out.println("please enter the lenght");
        double lenght = input.nextDouble();
        System.out.println("please enter the width");
        double width = input.nextDouble();
        double area;
        area = lenght*width;
        System.out.println("the area of rectangle is"+area);
        
    }
    
}
