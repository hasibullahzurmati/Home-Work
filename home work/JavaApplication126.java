
package javaapplication126;
import java.util.Scanner;
public class JavaApplication126 {

    public static void main(String[] args) {
        // TODO code application logic here
        Scanner input = new Scanner(System.in);
         System.out.println("enter a string:");
        String namestring = input.next();
        
        int lenghtString = namestring.length();
        char firstchar20 = namestring.charAt(0);
        
        System.out.println("the length is " + lenghtString + " and the first character is " + firstchar20);
    }
    
}
