import java.text.NumberFormat;
import java.util.Scanner;
import java.text.NumberFormat;

public class Main {

    public static String calculateMortgage(double p,double annualRate,double y) {
        double n = y * 12;
        double r = (annualRate/100) / 12;

        double results =
                p * (
                        (r * (Math.pow(1+r,n) )) / ( (Math.pow(1+r,n) - 1) )
                );

        String finalAmount = NumberFormat.getCurrencyInstance().format(results);

        return finalAmount;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //get the principal
        System.out.print("Principal: ");
        double principal = sc.nextDouble();

        // annual interest rate
        System.out.print("annual interest rate: ");
        double annualInterestRate = sc.nextDouble();

        //period
        System.out.print("Period (Years): ");
        double periodInYears= sc.nextDouble();

        //print out the mortgage
        System.out.println("Mortgage: " +calculateMortgage(principal,annualInterestRate,periodInYears));
    }
}
