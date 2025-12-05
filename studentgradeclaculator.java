import java.util.*;

public class GradeCalc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Lab: ");
        double lab = sc.nextDouble();
        System.out.print("Test: ");
        double test = sc.nextDouble();
        System.out.print("Exam: ");
        double exam = sc.nextDouble();

        double total = lab * 0.3 + test * 0.2 + exam * 0.5;
        System.out.println("Final grade = " + total);
    }
}
