package level3;

public class FamilyMain {
	public static void main(String[] args) {
		Family family=new Family("Боржигон",10);
		family.addMember(new Member("Ганбат","Аав", 1980));
		family.addMember(new Member("Сараа","Ээж", 1983));
		family.addMember(new Member("Номин","Охин", 2015));
		family.addMember(new Member("Тэмүүлэн","Хүү", 2008));
		
Member oldest=family.getOldest(2026);
System.out.println("Хамгийн ахмад: " + oldest.getName() + "("+oldest.getAge(2026)+" нас)");
System.out.println("Хүү: "+family.countByRelation("Хүү")+", Охин: "+family.countByRelation("Охин"));
System.out.println("removeMember(\"Номин\"): " +family.removeMember("Номин"));
System.out.println("removeMember(\"Бат\"): " + family.removeMember("Бат"));
family.printAll(2026);
}
}
