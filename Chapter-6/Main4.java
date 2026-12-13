// Java Constructors:-> A constructor in Java is a special method that is used to initialize objects
//The constructor is called when an object of a class is created.
// Create a Main class
// Create a Main class
public class Main4 {
  int x;  // Create a class attribute

  // Create a class constructor for the Main class
  public Main4() {
    x = 5;  // Set the initial value for the class attribute x
  }

  public static void main(String[] args) {
    Main4 myObj = new Main4(); // Create an object of class Main4 (This will call the constructor)  
    System.out.println(myObj.x); // Print the value of x
  }
}