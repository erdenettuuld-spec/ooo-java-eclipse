package level3;
import java.util.Scanner;
import java.util.Scanner;
public class PrimeNumberTask {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.print("n: ");
		int n = scanner.nextInt();
		boolean isPrime = true;
		int divisor = 0;
		if(n<2) {
			isPrime = false;
		} else {
			for(int i=2; i*i<=n; i++) {
				if(n%i==0) {
					isPrime=false;
					divisor=i;
					break;
				}
			}
		}
		if (isPrime) {
			System.out.println(n+ "-анхны тоо");
		} else {
			if(divisor !=0) {
				System.out.println(n+"- анхны тоо биш(" + divisor + "- т хуваагдана)");
			} else {
				System.out.println(n +" - анхны тоо биш");
			}
		}
		System.out.print("2.." + n + ": ");
		for(int i=2; i<=n; i++) {
			boolean isNumPrime = true;
			for(int j=2; j*j <= i; j++) {
				if(i%j==0) {
					isNumPrime = false;
					break;
				}
			}
			if (isNumPrime) {
				System.out.print(i+ " ");
			}
		}
		System.out.println();
		scanner.close();
	}
}
