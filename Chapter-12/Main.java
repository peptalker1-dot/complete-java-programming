/*
Java I/O Streams
- File Class (java.io): Manages files and directories (create, delete, check existence, get file size). It does not read or write file contents.
- I/O Streams: Used to read and write both text and binary data (images, audio, PDFs).
Types of Streams
1. Byte Streams: Handle binary data.
- Examples: FileInputStream, FileOutputStream.
2. Character Streams: Handle text data and character encoding.
- Examples: FileReader, FileWriter, BufferedReader, BufferedWriter.

Scanner reads text files and can split data into lines, words, and numbers.

FileInputStream reads raw bytes, making it suitable for binary files such as images, audio, and PDFs.

Remember:
- Scanner → Reads text.
- FileInputStream → Reads raw bytes (binary data).

*/
import java.io.FileInputStream;  // Import FileInputStream
import java.io.IOException;      // Import IOException

public class Main {
  public static void main(String[] args) {
    // try-with-resources: FileInputStream will be closed automatically
    try (FileInputStream input = new FileInputStream("filename.txt")) {

      int i;  // variable to store each byte that is read

      // Read one byte at a time until end of file (-1 means "no more data")
      while ((i = input.read()) != -1) {
        // Convert the byte to a character and print it to the console
        System.out.print((char) i);
      }

    } catch (IOException e) {
      // If an error happens (e.g. file not found), print an error message
      System.out.println("Error reading file.");
    }
  }
}