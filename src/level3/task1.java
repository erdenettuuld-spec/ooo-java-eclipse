package level3;
import java.util.Scanner;
public class task1 {
	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
        System.out.print("a b c: ");
        double a =sc.nextDouble();
        double b =sc.nextDouble();
        double c =sc.nextDouble();
         
        double p=a+b+c;
        double s=p/2.0;
        double area=Math.sqrt(s*(s-a)*(s-b)*(s-c));
        
        System.out.printf("P= %2f%n", p);
        System.out.printf("S= %.2f%n", area);
	}
}