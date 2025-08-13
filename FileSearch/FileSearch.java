package FileSearch;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class FileSearch {
    public static String searchFile(String fileName) {
        Path start = Paths.get(System.getProperty("user.dir"));
        
        try (var stream = Files.walk(start)) {
            Path foundPath = stream
                .filter(Files::isRegularFile)
                .filter(path -> path.getFileName().toString().equals(fileName))
                .findFirst()
                .orElse(null);

            return foundPath != null ? foundPath.toString() : null;
        } catch (IOException e) {
            return null;
        }

    }
}