import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class FileOperations {
    public static void main(String[] args) {
        // Define the file path (creates 'sample.txt' in your project's root folder)
        Path filePath = Paths.get("sample.txt");
        String contentToWrite = "Hello, World!\nWelcome to Java file handling.";

        try {
            // 1. Create and Write to the file
            // Files.writeString() creates the file if it doesn't exist, or overwrites it if it does.
            Files.writeString(filePath, contentToWrite);
            System.out.println("File created and written successfully.");

            // 2. Read from the file
            String contentRead = Files.readString(filePath);
            System.out.println("\n--- File Content ---");
            System.out.println(contentRead);

        } catch (IOException e) {
            System.out.println("An error occurred during file operations.");
            e.printStackTrace();
        }
    }
}

