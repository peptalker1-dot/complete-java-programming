//A package in Java is used to group related classes :->a fold
// a folder in a file directory

import java.util.Scanner;

class Main3 {
  public static void main(String[] args) {
    Scanner myObj = new Scanner(System.in);
    System.out.println("Enter username");

    String userName = myObj.nextLine();
    System.out.println("Username is: " + userName);
  }
}
