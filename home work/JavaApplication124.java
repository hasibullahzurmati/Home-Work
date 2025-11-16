
package javaapplication124;
import java.util.Scanner;
public class JavaApplication124 {

    
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner input = new Scanner(System.in);
          System.out.println("enter a letter:");
        String letter13 = input.next();
        letter13 = letter13.toUpperCase();
        
        char letter_13 = letter13.charAt(0);
        
        if(letter_13 == 'A' || letter_13 == 'E' || letter_13 == 'I' || letter_13 == 'O' || letter_13 == 'U')
            System.out.println("it is a vowel letter");
        else if (letter_13 >= 'A' && letter_13 <= 'Z')
            System.out.println("it is a constonant letter");
        else 
            System.out.println("this is an invalid letter");
    }
    
}
