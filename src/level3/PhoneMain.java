package level3;

public class PhoneMain {
public static void main(String[] args) {
	Phone phone = new Phone("Galaxy", 50);
	phone.call(10);
	phone.charge(100);
	phone.call(100);
	System.out.println("--------------------");
}
}
