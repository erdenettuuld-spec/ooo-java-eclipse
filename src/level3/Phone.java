package level3;

public class Phone {
private String model;
private int battery;

public Phone(String model, int battery) {
	this.model = model;
	if(battery < 0) {
		this.battery = 0;
	}else if (battery > 100) {
		this.battery = 100;
	} else {
		this.battery = battery;
	}
}
public void call(int min) {
	if(min<= 0) {
		return;
	}
	int needed = min*2;
	if(battery >= needed) {
		battery -=needed;
		System.out.println(min+ "мин ярилаа. Цэнэг: "+battery +"%");
	} else {
		int possibleMin = battery/2;
		battery=0;
		System.out.println("Цэнэг дууслаа:" + possibleMin + "мин ярив");
	}
}
public void charge(int min) {
	if(min <= 0) {
		return;
	}
	battery = Math.min(100, battery+min);
	System.out.println("Цэнэглэлээ. Цэнэг:" + battery + "%");
}
public boolean isLow() {
	return battery < 20;
}
}
