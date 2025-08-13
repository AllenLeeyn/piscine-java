
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Paths;

public class FileManager {
    public static void createFile(String fileName, String content) throws IOException {
        try (OutputStream out = new FileOutputStream(fileName)) {
            out.write(content.getBytes());
        }
    }

    public static String getContentFile(String fileName) throws IOException {
        byte[] bytes = Files.readAllBytes(Paths.get(fileName));
        return new String(bytes);
    }

    public static void deleteFile(String fileName) {
        try {
            Files.delete(Paths.get(fileName));

        } catch (NoSuchFileException e) {
            System.err.println("File not found: " + fileName);

        } catch (IOException e) {
            System.err.println("Error deleting file: " + e.getMessage());
        }
    }
}