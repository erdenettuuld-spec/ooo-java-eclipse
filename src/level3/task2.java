package level3;
import java.util.Scanner;
public class task2 {
	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		System.out.print("x1 y1");
		double x1 =sc.nextDouble();
		double y1 =sc.nextDouble();
		
		System.out.print("x1 y2: ");
		double x2=sc.nextDouble();
	    double y2=sc.nextDouble();
	     
	    double dx=x2-x1;
	    double dy=y2-y1;
	    
	    double distance = Math.hypot(dx, dy);
	    double angle= Math.toDegrees(Math.atan2(dy, dx));
	    
	    System.out.printf("Зай: %.2f%n", distance);
	    System.out.printf("Өнцөг: %.2f\u00B0", angle);
	    
	    sc.close();
		
	}
}