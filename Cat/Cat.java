import java.io.*;

public class Cat {
    public static void cat(String[] args) throws IOException {
        if (args == null || args.length == 0) {
            return;
        }

        try (Reader reader = new BufferedReader(new FileReader(args[0]))) {
            char[] buffer = new char[1024];
            int numRead;

            while ((numRead = reader.read(buffer)) != -1) {
                System.out.print(new String(buffer, 0, numRead));
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
    }
}
