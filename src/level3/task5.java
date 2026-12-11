package level3;
import java.util.Scanner;
public class task5 {
public static void main(String[] args) {
	Scanner scanner = new Scanner(System.in);
	System.out.print("P: ");
	double P = scanner.nextDouble();
	System.out.print("хүү :");
	double annualInterestRate = scanner.nextDouble();
	System.out.print("Сар: ");
	int n =scanner.nextInt();
	
	double r = annualInterestRate / 12.0 / 100.0;
	double compoundFactor = Math.pow(1+r, n);
	double monthlyPayment = P*r*compoundFactor/(compoundFactor -1);
	double totalPayment = monthlyPayment*n;
	double totalInterest = totalPayment - P;
	
	long roundedMonthlyPayment = Math.round(monthlyPayment);
	long roundedTotalPayment = Math.round(totalPayment);
	long roundedTotalInterest = Math.round(totalInterest);
	
	System.out.printf("Сарын төлбөр : %,d₮%n", roundedMonthlyPayment);
	System.out.printf("Нийт :  %,d₮%n", roundedTotalPayment);
	System.out.printf("Нийт хүү :  %,d₮%n", roundedTotalInterest);
	
	scanner.close();
	
	
			
}
}
