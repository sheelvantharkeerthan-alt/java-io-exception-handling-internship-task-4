import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileUpdateExample {
    public static void main(String[] args) {
        Path path = Path.of("task4-data.txt");
        try {
            String content = Files.readString(path);
            String updated = content.replace("First line.", "Updated line.");
            Files.writeString(path, updated);
            System.out.println("File updated successfully.");
        } catch (IOException e) {
            System.out.println("Update failed: " + e.getMessage());
        }
    }
}
