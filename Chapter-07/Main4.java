//The Java API is a library of prewritten classes, that are free to use, included in the Java Development Environment
import java.util.Scanner;

class Main4 {
  public static void main(String[] args) {
    Scanner myObj = new Scanner(System.in);
    System.out.println("Enter username");

    String userName = myObj.nextLine();
    System.out.println("Username is: " + userName);
  }
}

