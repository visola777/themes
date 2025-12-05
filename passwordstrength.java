public class PasswordCheck {
    public static void main(String[] args) {
        String p = "Abc12!";

        boolean longOk = p.length() >= 6;
        boolean upper = p.matches(".*[A-Z].*");
        boolean digit = p.matches(".*[0-9].*");
        boolean spec = p.matches(".*[!@#$%^&*].*");

        int score = (longOk?1:0) + (upper?1:0) + (digit?1:0) + (spec?1:0);

        System.out.println(score >= 3 ? "Strong" : "Weak");
    }
}
