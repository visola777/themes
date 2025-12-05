import java.util.*;

public class Library {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<String> books = new ArrayList<>();

        while (true) {
            System.out.print("cmd(add/list/remove/exit): ");
            String c = sc.next();

            if (c.equals("add")) {
                sc.nextLine();
                books.add(sc.nextLine());
            } else if (c.equals("list")) {
                for (int i = 0; i < books.size(); i++)
                    System.out.println(i + ": " + books.get(i));
            } else if (c.equals("remove")) {
                books.remove(sc.nextInt());
            } else break;
        }
    }
}
