package level3;
class Rectangle {
double width;
double height;
public double area() {
	return width * height;
}

public double perimeter() {
	return 2 * (width + height);
}
}

public class task6{
	public static void main(String[] args) {
	Rectangle r1 = new Rectangle();
	r1.width = 4.0;
	r1.height = 5.0;
	
	Rectangle r2 = new Rectangle();
	r2.width = 3.0;
	r2.height = 8.0;
	double area1 = r1.area();
	double area2 = r2.area();
	double peri1 = r1.perimeter();
	double peri2 = r2.perimeter();
	double maxArea = Math.max(area1, area2);
	
	System.out.printf("1-р: %.0f %.0f   2-р: %.0f %.0f%n", r1.width, r1.height, r2.width, r2.height);
	System.out.printf("Талбай: %.1f, %.1f%n", area1, area2);
	System.out.printf("Периметр: %.1f, %.1f%n", peri1, peri2);
	System.out.printf("Их талбай: %.1f%n", maxArea);
	
			
	}
}
