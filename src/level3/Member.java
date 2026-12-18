package level3;

public class Member {
private String name;
private String relation;
private int birthYear;
public Member(String name, String relation,int birthYear) {
	this.name=name;
	this.relation=relation;
	this.birthYear=birthYear;
}
public String getName() {
	return name;
}
public String getRelation() {
	return relation;
}
public int getAge(int year) {
	return year - birthYear;
}
}
