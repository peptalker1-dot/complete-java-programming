/*BufferedReader & BufferedWriter
- BufferedReader: Reads text files efficiently, line by line using readLine().
- BufferedWriter: Writes text efficiently and adds new lines using newLine().
Both use a memory buffer to improve performance.

Common combinations:
- BufferedReader + FileReader → Reading text.
- BufferedWriter + FileWriter → Writing text.*/
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Main3 {
  public static void main(String[] args) {
    try (BufferedReader br = new BufferedReader(new FileReader("filename.txt"))) {
      String line;
      while ((line = br.readLine()) != null) {
        System.out.println(line);
      }
    } catch (IOException e) {
      System.out.println("Error reading file.");
    }
  }
}