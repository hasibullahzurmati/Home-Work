
package javaapplication114;
import java.util.Scanner;

public class JavaApplication114 {

    public static void main(String[] args) {
        // TODO code application logic here
        Scanner input = new Scanner(System.in);
        
            int num1 = (int)(Math.random() * 10);
            int num2 = (int)(Math.random() * 10);
            int num3 = (int)(Math.random() * 10);
            
            int compResult = num1 + num2 + num3;
            System.out.println("what is the result of " + num1 + " + " + num2 + " + " + num3 + "?");
            int userResult = input.nextInt();
            
            if (compResult == userResult)
                System.out.println("that was correct!");
            else 
                System.out.println("wrong answer!");
    }
    
}
