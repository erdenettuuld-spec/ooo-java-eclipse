package level3;


public class Family {
private String familyName;
private Member[] members;
private int count;
public Family (String familyName, int capacity) {
	this.familyName=familyName;
	this.members=new Member[capacity];
	this.count=0;
}
	public void addMember(Member m) {
		if(count <members.length) {
			members[count]=m;
			count++;
		}
	}
	

//avarga zagvar
public Member getOldest(int year) {
	if(count==0) {
		return null;
	}
	Member oldest=members[0];
	for(int i=1; i<count; i++) {
		if(members[i].getAge(year) > oldest.getAge(year)) {
			oldest=members[i];
		}
	}
	return oldest;
}
//hamaaralaar tooloh
public int countByRelation(String relation) {
	if(relation==null) {
		return 0;
	}
	int total = 0;
	for(int i=0; i<count;i++) {
		if(relation.equals(members[i].getRelation())) {
			total++;
		}
	}
	return total;
}
//ustgaad massiviig shahah
public boolean removeMember(String name) {
	if(name==null) {
		return false;
	}
	int index=-1;
	for(int i=0;i<count;i++) {
		if(name.equals(members[i].getName())) {
			index=i;
			break;
		}
	}
	if(index==-1) {
		return false;
	}
	for(int i=index; i<count-1;i++) {
		members[i]=members[i+1];
	}
	members[count-1]=null;
	count--;
	return true;
}
public void printAll(int year) {
	System.out.println(familyName+"гэр бүл("+count +"гишүүн):");
	for(int i=0; i<count;i++) {
		Member m=members[i];
		System.out.printf("%-10s %-8 %d нас%n", m.getName(), m.getRelation(),m.getAge(year));
	}
  }
}
