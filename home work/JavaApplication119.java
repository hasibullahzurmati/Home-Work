
package javaapplication119;
import java.util.Scanner;

public class JavaApplication119 {

   
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner input = new Scanner(System.in);
        
        System.out.println("enter an ASCII code between 0 and 127");
        int ascii8 = input.nextInt();
        char character8 = (char)(ascii8);
        System.out.println("the character is " + character8);
    }
    
}
