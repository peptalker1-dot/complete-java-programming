//Method Scope:-> Variables declared inside a method are only accessible within that method
public class Main6 {
  static void myMethod() {
    int x = 5; // x is only accessible within this method
    System.out.println(x);
  }

  public static void main(String[] args) {
    myMethod();
  }
}