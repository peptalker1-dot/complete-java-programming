//Append to a Text File
//To add new content at the end of an existing file without deleting previous content, pass true to FileWriter.
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Main2 {
  public static void main(String[] args) {
    // true = append mode
    try (BufferedWriter bw = new BufferedWriter(new FileWriter("filename.txt", true))) {
      bw.newLine();                      // move to a new line
      bw.write("Appended line");         // add new text at the end
      System.out.println("Successfully appended to the file.");
    } catch (IOException e) {
      System.out.println("Error writing file.");
    }
  }
}
