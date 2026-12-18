//Java does not have a built-in Date class, but we can import the java.time package to work with the date and time API. 
// The package includes many date and time classes.
import java.time.LocalTime; // import the LocalTime class

public class Main {
  public static void main(String[] args) {
    LocalTime myObj = LocalTime.now();
    System.out.println(myObj);
  }
}