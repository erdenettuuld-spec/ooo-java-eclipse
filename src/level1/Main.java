package level1;
import java.util.Scanner;
public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String name = sc.nextLine();
		int age = sc.nextInt();
		sc.nextLine();
		String major = sc.nextLine();
		double gpa = sc.nextDouble();
		
		System.out.println("===== ОЮУТНЫ КАРТ =====");
		System.out.printf("%-9s: %s%n", "Нэр", name);
		System.out.printf("%-9s: %d%n", "Нас", age);
		System.out.printf("%-9s: %s%n", "Мэргэжил", major);
	    System.out.printf("%-9s: %.2f%n", "Голч", gpa);
	    System.out.println("=======================");
	    
	    sc.close();
	    
    }
}
