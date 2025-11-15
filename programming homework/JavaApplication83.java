
package javaapplication83;
import java.util.Scanner;

public class JavaApplication83 {

    public static void main(String[] args) {
        // TODO code application logic here
        Scanner input = new Scanner(System.in);
        int num1 = (int)(Math.random()*10);
        int num2 = (int)(Math.random()*10);
        System.out.println("what is "+num1+"+"+num2+"?");
        int answer = input.nextInt();
        while(answer!=num1+num2){
            System.out.println("your answer is wrong please try again");
            System.out.println("what is"+num1+"+"+num2+"?");
            answer = input.nextInt();
        }

        System.out.println("your perfect");
        
            
        
    }
    
}
