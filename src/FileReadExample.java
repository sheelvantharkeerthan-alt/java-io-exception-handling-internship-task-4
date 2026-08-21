import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileReadExample {
    public static void main(String[] args) {
        Path path = Path.of("task4-data.txt");
        try {
            String content = Files.readString(path);
            System.out.println("File content:");
            System.out.println(content);
        } catch (IOException e) {
            System.out.println("Read failed: " + e.getMessage());
        }
    }
}
