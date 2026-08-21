import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileWriteExample {
    public static void main(String[] args) {
        Path path = Path.of("task4-data.txt");
        try {
            Files.writeString(path, "Java I/O Task 4\nFirst line.");
            System.out.println("File written successfully.");
        } catch (IOException e) {
            System.out.println("Write failed: " + e.getMessage());
        }
    }
}
