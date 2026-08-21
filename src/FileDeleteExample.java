import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileDeleteExample {
    public static void main(String[] args) {
        Path path = Path.of("task4-data.txt");
        try {
            boolean deleted = Files.deleteIfExists(path);
            System.out.println(deleted ? "File deleted successfully." : "File did not exist.");
        } catch (IOException e) {
            System.out.println("Delete failed: " + e.getMessage());
        }
    }
}
