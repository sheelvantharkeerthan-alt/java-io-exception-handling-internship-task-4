import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class CheckedExceptionExample {
    public static void main(String[] args) {
        try {
            String text = Files.readString(Path.of("missing-file.txt"));
            System.out.println(text);
        } catch (IOException e) {
            System.out.println("Handled checked exception: " + e.getMessage());
        }
    }
}
