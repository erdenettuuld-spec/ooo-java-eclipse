package level3;

public class TestMain {
public static void main(String[] args) {
	book book = new book("Java програмчлал", "Б. Бат",320);
	book.printInfo();
	book.borrow();
	book.borrow();
	book.printInfo();
	
	System.out.println("----------------------");
	
	
}
}
