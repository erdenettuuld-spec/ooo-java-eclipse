package level3;
import java.util.Scanner;
public class task4 {
static final double VAT_RATE=0.10;
public static void main(String[] args) {
	Scanner scanner=new Scanner(System.in);
	System.out.print("Барааны нэр :");
	String itemName=scanner.nextLine();
	System.out.print("Нэгж үнэ :");
	double unitPrice=scanner.nextDouble();
	System.out.print("Тоо ширхэг :");
	int quantity=scanner.nextInt();
	System.out.print("Хөнгөлөлт (%) :");
	double discountPercent=scanner.nextDouble();
	
	double subtotal = unitPrice * quantity;
	double discountAmount = subtotal * discountPercent/ 100.0;
	double discountedTotal = subtotal - discountAmount;
	double vatAmount = discountedTotal * VAT_RATE;
	double finalTotal = discountedTotal + vatAmount;
	
	long roundedSubtotal = Math.round(subtotal);
	long roundedDiscount = Math.round(discountAmount);
	long roundedVat = Math.round(vatAmount);
	long roundedFinalTotal = Math.round(finalTotal);
	
	System.out.println("-------------------------");
	System.out.printf("Нийт үнэ  : %,d₮%n", roundedSubtotal);
	System.out.printf("Хөнгөлөлт   : -%,d₮%n", roundedDiscount);
	System.out.printf("НӨАТ (10%%)  : %,d₮%n", roundedVat);
	System.out.printf("Төлөх дүн  : %,d₮%n", roundedFinalTotal);
	System.out.println("-------------------------");
	
	scanner.close();
}
}
