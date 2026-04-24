import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.List;

public class FileHandling {
    public static void main(String[] args) {
        try (FileReader f = new FileReader("Output.txt");
                BufferedReader b = new BufferedReader(f)) {
            String line = b.readLine();
            int i = 1;
            while(line != null) {
                System.out.println("Line " + i + ": " + line);
                line = b.readLine();
                i++;
            }
            
        } catch (IOException e) {
            System.out.println("Error when reading from a file: " + e.getMessage());
        }
    }
}
