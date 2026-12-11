package level3;

public class Temperature {
private double celsius;
public Temperature(double celsius) {
	setCelsius(celsius);
}
public double getCelsius() {
	return celsius;
}
public void setCelsius(double celsius) {
	if(celsius < -273.15) {
		System.out.println("Боломжгүй: -300.0 <-273.15");
		System.out.println("Утга өөрчлөгдсөнгүй: " + this.celsius + "°C");
		return;
	}
	this.celsius = celsius;
}
public double getFahrenheit(){
	return celsius * 9.0/5.0+32;
}

public double getKelvin() {
	return celsius + 273.15;
}
}
