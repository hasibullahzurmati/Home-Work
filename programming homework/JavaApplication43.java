
package javaapplication43;
import java.util.Scanner;

public class JavaApplication43 {

   
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner input = new Scanner(System.in);
      
      
      double number;
        System.out.println("pleace enter the number");
        number = input.nextDouble();
        if(number/2==0)
            System.out.println("the nuumber is even");
        if(number/2==1)
            System.out.println("the number is odd");
      
        
    }
    
}
