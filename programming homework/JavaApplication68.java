
package javaapplication68;
import java.util.Scanner;

public class JavaApplication68 {


    public static void main(String[] args) {
        // TODO code application logic here
        Scanner input = new Scanner(System.in);
        System.out.println("please enter the year");
        int year = input.nextInt();
        if(year%4==0 && year%100!=0 || year%400==0)
            System.out.println("the year is leap");
        else
            System.out.println("the year is not leap");
                    
    }
    
}
