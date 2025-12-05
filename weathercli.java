import java.util.*;

public class Weather {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("City: ");
        String city = sc.nextLine();

        System.out.println("Weather in " + city + ": 15°C, Clear Sky");
    }
}
