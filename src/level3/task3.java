package level3;
import java.util.Scanner;
public class task3 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("a: ");
		double a= Double.parseDouble(sc.nextLine().trim());
		System.out.print("b: ");
		double b= Double.parseDouble(sc.nextLine().trim());
		System.out.print("c: ");
		double c= Double.parseDouble(sc.nextLine().trim());
		
		if (!(a+b>c && a+c>b && b+c>a)) {
			System.out.println("Гурвалжин үүсэхгүй");
			return;
		}
		String sideType;
		if (a == b && b == c) {
			sideType = "Тэгш талт";
		} else if (a == b|| b == c || a == c) {
			sideType = "Адил хажуут";
		} else {
			sideType = "Элдэв талт";
		}
        
		double max = Math.max(a,Math.max(b,c));
		double sumSquares = a*a+b*b+c*c;
		double target = 2.0*max * max;
		boolean isRight = Math.abs(sumSquares - target) <1e-9;
		
		if (isRight) {
			System.out.println(sideType +", тэгш өнцөгт гурвалжин");
		} else {
			System.out.println(sideType +" гурвалжин");
		}
		sc.close();
		
		
	}

}
