package level3;
import java.util.Scanner;
public class SimpleCalculator {
public static void main(String[] args) {
	Scanner scanner = new Scanner(System.in);
	System.out.print("Илэрхийлэл: ");
	String expr = scanner.nextLine().trim();
	int firstSpace = expr.indexOf(' ');
	int lastSpace = expr.lastIndexOf(' ');
	if (firstSpace == -1 || firstSpace == lastSpace) {
		
	System.out.println("Илэрхийллийн формат буруу байна! Жишээ: 12.5 * 4");
	scanner.close();
	return;
	}
	String leftStr = expr.substring(0, firstSpace).trim();
	String operator = expr.substring(firstSpace + 1, lastSpace).trim();
	String rightStr = expr.substring(lastSpace + 1).trim();
	double a = Double.parseDouble(leftStr);
	double b = Double.parseDouble(rightStr);
	switch (operator) {
	case "+" -> System.out.println("= " + (a+b));
	case "-" -> System.out.println("= " + (a-b));
	case "*" -> System.out.println("= " + (a*b));
	case "/" -> {
		if(b==0) {
			System.out.println("Тэгд хуваах боломжгүй!");
		} else {
			System.out.println("= "+ (a/b));
		}
	}
	case "%" -> {
	if (b == 0) {
		System.out.println("Тэгд хуваах боломжгүй!");
	} else {
		System.out.println("= " + (a % b));
	}
	} 
	default -> System.out.println("Танихгүй оператор!");
	}
	scanner.close();
	
  }
}
