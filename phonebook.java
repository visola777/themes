import java.util.*;

public class Phonebook {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Map<String, String> pb = new HashMap<>();

        while (true) {
            System.out.print("cmd(add/get/all/exit): ");
            String c = sc.next();

            if (c.equals("add")) {
                System.out.print("Name: ");
                String name = sc.next();
                System.out.print("Phone: ");
                String phone = sc.next();
                pb.put(name, phone);
            } else if (c.equals("get")) {
                System.out.print("Name: ");
                System.out.println(pb.get(sc.next()));
            } else if (c.equals("all")) {
                System.out.println(pb);
            } else break;
        }
    }
}
