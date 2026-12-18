package level3;

public class Books {
private String title;
private boolean borrowed;
public Books(String title) {
	this.title=title;
	this.borrowed=false;
}
public String getTitle() {
	return title;
}
public boolean isBorrowed() {
	return borrowed;
}
public void setBorrowed(boolean borrowed) {
	this.borrowed=borrowed;
}


}


