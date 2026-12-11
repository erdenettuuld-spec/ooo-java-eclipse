package level3;
import java.util.Scanner;
public class MembershipDiscount {
public static void main(String[] args) {
	Scanner scanner = new Scanner(System.in);
	System.out.print("Дүн (₮):");
	double amount = scanner.nextDouble();
	scanner.nextLine();
	System.out.print("Гишүүнчлэл: ");
	String membershipInput = scanner.nextLine();
	String type = membershipInput.trim().toUpperCase();
	int baseDiscount = switch (type) {
	case "GOLD" -> 15;
	case "SILVER" -> 10;
	case "BRONZE" -> 5;
	default -> 0;
	};
	int extraDiscount = 0;
	if (amount >=100000) {
		extraDiscount = 2;
	}
	int totalDiscountPercent = baseDiscount + extraDiscount;
	double discountAmount = amount * totalDiscountPercent/100.0;
	double finalAmount = amount - discountAmount;
	long roundedDiscount = Math.round(discountAmount);
	long roundedFinalAmount = Math.round(finalAmount);
	System.out.println("------------------------------");
	if (extraDiscount > 0 && baseDiscount > 0) {
		System.out.printf("Хөнгөлөлт: %d%% (%d%% + %d%%)%n",totalDiscountPercent,baseDiscount,extraDiscount);
	}else {
		System.out.printf("Хөнгөлөлт: %d%%%n", totalDiscountPercent);
	}
	System.out.printf("Хасагдах : %d₮%n", roundedDiscount);
	System.out.printf("Төлөх дүн: %,d₮%n", roundedFinalAmount);
	System.out.println("------------------------------");
	scanner.close();
}
}
