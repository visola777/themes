import java.util.*;

public class CurrencyConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double kurs = 12800;

        System.out.print("USD: ");
        double usd = sc.nextDouble();

        System.out.println("UZS = " + (usd * kurs));
    }
}
