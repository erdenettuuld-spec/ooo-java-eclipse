package level3;
import java.util.Scanner;
public class TemperatureAnalysis {
    public static void main(String[] args) {
       
        int[] temp = {-18, -22, -25, -19, -15, -21, -12};
        String[] days = {"Даваа", "Мягмар", "Лхагва", "Пүрэв", "Баасан", "Бямба", "Ням"};

       
        double sum = 0;
        for (int t : temp) {
            sum += t;
        }
        double average = sum / temp.length;

       
        int minTemp = temp[0];
        int minIndex = 0;
        for (int i = 1; i < temp.length; i++) {
            if (temp[i] < minTemp) {
                minTemp = temp[i];
                minIndex = i;
            }
        }

        
        int warmDaysCount = 0;
        String warmDaysList = "";
        for (int i = 0; i < temp.length; i++) {
            if (temp[i] > average) {
                warmDaysCount++;
                warmDaysList += days[i] + " (" + temp[i] + "°C)\n";
            }
        }

        
        System.out.printf("Дундаж: %.2f°C\n", average);
        System.out.println("Хамгийн хүйтэн: " + days[minIndex] + " (" + minTemp + "°C)");
        System.out.println("Дунджаас дулаан " + warmDaysCount + " өдөр:");
        System.out.print(warmDaysList);
    }
}

