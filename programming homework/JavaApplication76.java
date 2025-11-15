
package javaapplication76;
import java.util.Scanner;

public class JavaApplication76 {

  
    public static void main(String[] args) {
        // TODO code application logic here
        int coin = ((int)Math.random()*2);
        Scanner input = new Scanner(System.in);
        System.out.println("guess heads(0) or tails(1)");
        int guess = input.nextInt();
        if(guess!=0 && guess!=1)
            System.out.println("wrong number");
        System.out.println("coin is "+(coin == 0?"heads":"tails"));
        if(guess == coin)
            System.out.println("your guess is correct");
        else
            System.out.println("your guess is incorrect");
                
                
            
    }
    
}
