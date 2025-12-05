import java.nio.file.*;
import java.util.*;

public class FileAnalyzer {
    public static void main(String[] args) throws Exception {
        String text = Files.readString(Path.of("test.txt"));
        String[] words = text.split("\\s+");

        System.out.println("Chars: " + text.length());
        System.out.println("Words: " + words.length);
    }
}
