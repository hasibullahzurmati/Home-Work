
package javaapplication125;
import java.util.Scanner;
public class JavaApplication125 {

    public static void main(String[] args) {
        // TODO code application logic here
        Scanner input = new Scanner(System.in);
                System.out.println("enter a letter:");
        char letter15 = input.next().toUpperCase().charAt(0);
        
        if (letter15 >= 'A' && letter15 <= 'Z'){
            if (letter15 >= 'A' && letter15 <= 'C')
                System.out.println("the corresponding number is 2");
            else if(letter15 >= 'D' && letter15 <= 'F')
                System.out.println("the corresponding number is 3");
            else if(letter15 >= 'G' && letter15 <= 'I')
                System.out.println("the corresponding number is 4");
            else if(letter15 >= 'J' && letter15 <= 'L')
                System.out.println("the corresponding number is 5");
            else if(letter15 >= 'M' && letter15 <= 'O')
                System.out.println("the corresponding number is 6");
            else if(letter15 >= 'P' && letter15 <= 'S')
                System.out.println("the corresponding number is 7");
            else if(letter15 >= 'T' && letter15 <= 'V')
                System.out.println("the corresponding number is 8");
            else if(letter15 >= 'W' && letter15 <= 'Z')
                System.out.println("the corresponding number is 9");
        }
        else 
            System.out.println("an invalid input was entered");
    }
    
}
