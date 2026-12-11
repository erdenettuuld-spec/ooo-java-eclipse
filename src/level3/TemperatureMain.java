package level3;

public class TemperatureMain {
public static void main(String[] args) {
	Temperature temp = new Temperature (25.0);
	System.out.println(temp.getCelsius() + "°C= " + temp.getFahrenheit() + "°F = "+ temp.getKelvin() + "K");
	temp.setCelsius(-300.0);
}
}
