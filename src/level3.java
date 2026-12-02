import java.util.Scanner;


public class level3 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("Регистр: ");
		String reg = scanner.nextLine().trim();
		
		if (reg.length() != 10) {
			System.out.println("Буруу дугаар!");
			scanner.close();
			return;
			
		}
		
		int year = Integer.parseInt(reg.substring(2,4));
		int month = Integer.parseInt(reg.substring(4,6));
		int day = Integer.parseInt(reg.substring(6,8));
		
		if(month > 20) {
			year = 2000 + year;
			month = month - 20;
	    } else {
			year = 1900 + year;
		}
		System.out.printf("Төрсөн огноо: %d-%02d-%02d%n", year, month,day);
		scanner.close();
	}

}
