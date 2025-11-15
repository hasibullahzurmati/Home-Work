
package javaapplication71;
import java.util.Scanner;
public class JavaApplication71 {

   
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner input = new Scanner(System.in);
        System.out.println("please enter the fahrenhight");
        double fahrenhight = input.nextDouble();
        double cilesius;
        cilesius = 5/9f*(fahrenhight-32);
        
        System.out.println("the cilesius is"+cilesius);
                
        
    }
    
}
