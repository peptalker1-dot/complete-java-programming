//Since Java 7, try-with-resources automatically closes resources declared inside try(...), even if an exception occurs.
import java.io.FileOutputStream;
import java.io.IOException;

public class Main2 {
  public static void main(String[] args) {
    // resource is opened inside try()
    try (FileOutputStream output = new FileOutputStream("filename.txt")) {
      output.write("Hello".getBytes());
      // no need to call close() here
      System.out.println("Successfully wrote to the file.");
    } catch (IOException e) {
      System.out.println("Error writing file.");
    }
  }
}
