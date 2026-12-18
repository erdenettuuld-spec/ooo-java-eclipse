package level3;

public class Calculator {
public int add(int a, int b) {
	return a+b;
}
public double add(double a,double b) {
	return a+b;
}
public int add(int a,int b,int c) {
	return add(add(a,b),c);
}
public int add(int[] nums) {
	if(nums==null) {
		return 0;
	}
	int sum=0;
	for(int n:nums) {
		sum+=n;
	}
	return sum;
}
public int max(int a, int b) {
	return(a>=b) ? a:b;
}
public int max(int[] nums) {
	if(nums == null || nums.length==0) {
		throw new IllegalArgumentException("Массив хоосон эсвэл null байна.");
	}
	int currentMax = nums[0];
	for(int n: nums) {
		if(n>currentMax) {
			currentMax = n;
		}
	}
	return currentMax;
}
}
