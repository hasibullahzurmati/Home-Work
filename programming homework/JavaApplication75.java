
package javaapplication75;
import java.util.Scanner;

public class JavaApplication75 {

   
    public static void main(String[] args) {
        // TODO code application logic here
       
        int num1 = ((int)Math.random()*100);
        int num2 = ((int)Math.random()*100);
        Scanner input = new Scanner(System.in);
        System.out.println("what is"+num1+"+"+num2+"?");
        int answer = input.nextInt();
        
        if(answer==num1+num2)
            System.out.println("your answer is correct");
        else
            System.out.println("your answer is wrong ");
    }
    
}
