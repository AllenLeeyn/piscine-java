import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Capitalize {
    public static void capitalize(String[] args) throws IOException {
        if (args == null || args.length != 2) {
            throw new IllegalArgumentException("At least two arguments are required.");
        }
        String in = new String(Files.readAllBytes(Paths.get(args[0])));
        String[] words = in.split("\\s+");

        String result = "";
        for (int i = 0; i < words.length; i++) {
            if (words[i].trim().isEmpty()) continue;
            if (!result.equals("")) {
                result += " ";
            } 
            result += words[i].substring(0, 1).toUpperCase() +
                words[i].substring(1).toLowerCase();
        }
        
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(args[1]))) {
            writer.write(result);
        } catch (IOException e) {
            System.err.println("Error writing file: " + e.getMessage());
        }

    }
}