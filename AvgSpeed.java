//  **Average Speed Calculator**

//     Accept distance in kilometers and time in hours. Calculate average speed in km/hr.
//     Formula: Speed = Distance / Time
import java.util.Scanner;

public class AvgSpeed {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the Distance in KM:");
        double distance = input.nextDouble();
        System.out.println("Enter the time in hour:");
        double time = input.nextDouble();
        if (time > 0) {
            double avg = (distance / time);
            System.out.println("Avg speed is:" + avg + "km/hr");
            input.close();
        } else {
            System.out.println("Time must greater than 0");
        }

    }
}
