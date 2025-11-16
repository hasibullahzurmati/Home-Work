
package javaapplication96;
import java.util.Scanner;

public class JavaApplication96 {

    public static void main(String[] args) {
        // TODO code application logic here
        Scanner input = new Scanner (System.in);
          System.out.println("Plaze enter the distance for drive ");
         double distance_drive = input.nextDouble();
         System.out.println("Plaze enter the fuel of the car per galln");
         double fuel_per_galln = input.nextDouble();
         System.out.println("Plaze enter price per galln ");
         double price_per_galln = input.nextDouble();
         double cost_drive = (distance_drive/fuel_per_galln)*price_per_galln;
         System.out.println("the total cost is "+cost_drive);
    }
    
}
