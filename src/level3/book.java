package level3;

public class book {
private String title;
private String author;
private int pages;
private boolean available;
public void borrow() {
	if (available) {
		available = false;
		System.out.println("Зээллээ.");
	}else {
		System.out.println("Энэ ном зээлэгдсэн байна.");
	}
}
public book(String title, String author, int pages) {
	this.title = title;
	this.author = author;
	this.pages = pages;
	this.available = true;
	
	}


public String getTitle() {
	return title;
}
public String getAuthor() {
	return author;
}
public int getPages() {
	return pages;
}
public boolean isAvailable() {
	return available;
}
public void returnBook() {
	available = true;
}
public void printInfo() {
	String status = available ? "байгаа": "зээлэгдсэн";
	System.out.println("<<"+ title +">> -"+ author + ","+pages + "x. ["+ status +"]");
}
}
