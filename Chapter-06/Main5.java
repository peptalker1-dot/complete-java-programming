//Java this Keyword
//The this keyword in Java refers to the current object in a method or constructor.
//The this keyword is often used to avoid confusion when class attributes have the same name as method or constructor parameters.
public class Main5{
  int x;  // Class variable x

  // Constructor with one parameter x
  public Main5(int x) {
    this.x = x; // refers to the class variable x
  }

  public static void main(String[] args) {
    // Create an object of Main5 and pass the value 5 to the constructor
    Main5 myObj = new Main5(5);
    System.out.println("Value of x = " + myObj.x);
  }
}