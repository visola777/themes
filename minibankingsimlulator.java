import java.util.*;

public class Banking {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double balance = 0;

        while (true) {
            System.out.print("cmd(add/withdraw/balance/exit): ");
            String c = sc.next();

            if (c.equals("add")) {
                balance += sc.nextDouble();
            } else if (c.equals("withdraw")) {
                balance -= sc.nextDouble();
            } else if (c.equals("balance")) {
                System.out.println("Balance: " + balance);
            } else break;
        }
    }
}
