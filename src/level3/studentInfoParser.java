package level3;
import java.util.Scanner;
public class studentInfoParser {
public static void main(String[] args) {
	Scanner scanner = new Scanner(System.in);
	
	System.out.print("Мэдээлэл: ");
	String input = scanner.nextLine();
	int firstSemi = input.indexOf(';');
	int lastSemi = input.lastIndexOf(';');
	String name = input.substring(0,firstSemi).trim();
	String ageStr = input.substring(firstSemi+1, lastSemi).trim();
	String gpaStr = input.substring(lastSemi +1).trim();
	
	int age = Integer.parseInt(ageStr);
	double gpa = Double.parseDouble(gpaStr);
	String scholarship = (gpa >=3.5) ? "Хамрагдана" : "Хамрагдахгүй" ;
	System.out.printf("Нэр : %s%n",name);
	System.out.printf("Нас : %d%n",age);
	System.out.printf("Голч : %.2f%n",gpa);
	System.out.printf("Тэтгэлэг : %s%n",scholarship);
	
	scanner.close();
}
}
