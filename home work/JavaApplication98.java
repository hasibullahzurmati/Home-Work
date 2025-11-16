
package javaapplication98;

import java.util.Scanner;
public class JavaApplication98 {

 
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the side of of hexagon ");
        double side = input.nextDouble();
        double area = (3*Math.pow(3,0.5)*side*side)/2;
        System.out.println(" the Area of hexagon is "+area);
    }
    
}
