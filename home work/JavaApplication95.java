
package javaapplication95;
import java.util.Scanner;
public class JavaApplication95 {

  
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner input = new Scanner(System.in);
        System.out.println("Plaze enter your investment amount");
        double investmentAmount = input.nextDouble();
        System.out.println("Plaze enter your annual intrest rste");
        double annual_interst_rate = input.nextDouble();
        double monthlyInterestRate = (annual_interst_rate/12)/100;
        System.out.println("Plaze Enter number of year ");
        double number_of_year = input.nextDouble();
        double futureInvestmentValue = investmentAmount *Math.pow((1+monthlyInterestRate),number_of_year *12);
        System.out.println(futureInvestmentValue);
    }
    
}
