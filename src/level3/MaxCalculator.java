package level3;

public class MaxCalculator {
public static void main(String[] args) {
	Calculator calc=new Calculator();
	int[]arr= {4,8,15};
	System.out.println("add(2, 3)="+calc.add(2, 3));
	System.out.println("add(2.5, 3.5)="+calc.add(2.5, 3.5));
	System.out.println("add(1, 2, 3)="+calc.add(1, 2,3));
	System.out.println("add({4, 8, 15})="+calc.add(arr));
	System.out.println("max(7, 3)="+calc.max(7, 3));
	System.out.println("max({4, 8, 15})="+calc.max(arr));
}
}
