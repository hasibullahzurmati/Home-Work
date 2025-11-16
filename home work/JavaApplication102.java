
package javaapplication102;
import java.util.Scanner;
public class JavaApplication102 {

   
    public static void main(String[] args) {
        // TODO code application logic here
            Scanner input = new Scanner(System.in);
        System.out.println("Enter the number of year");
        int year = input.nextInt();
        int brith = year*(31536000+ 312032486);
        System.out.println(brith);
    }
    
}
