import java.util.*;

public class TodoApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<String> tasks = new ArrayList<>();

        while (true) {
            System.out.print("Command (add/list/del/exit): ");
            String cmd = sc.next();

            if (cmd.equals("add")) {
                System.out.print("Task: ");
                sc.nextLine();
                tasks.add(sc.nextLine());
            } else if (cmd.equals("list")) {
                for (int i = 0; i < tasks.size(); i++)
                    System.out.println(i + ": " + tasks.get(i));
            } else if (cmd.equals("del")) {
                System.out.print("Index: ");
                tasks.remove(sc.nextInt());
            } else if (cmd.equals("exit")) break;
        }
    }
}
