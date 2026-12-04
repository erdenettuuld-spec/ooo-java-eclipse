package level3;
import java.util.Scanner;
public class main {
	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		System.out.print("Тоо: ");
		int n = sc.nextInt();
		int d1 = n/1000;  //Мянгатын орон
		int d2 = (n/100)%10;  //Зуутын орон
		int d3 = (n/10)%10;   //Аравтын орон
		int d4 = n%10;         //Нэгжийн орон
		 
		int sum = d1+d2+d3+d4;
		int reversed = d4*1000+d3*100+d2*10+d1;
		
		System.out.println("Нийлбэр: "+ sum);
		System.out.println("Урвуу :"+ reversed);
	}

}
