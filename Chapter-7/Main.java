//The public keyword is an access modifier, meaning that it is used to set the access level for classes, attributes
//Access Modifiers - controls the access level
//Non-Access Modifiers - do not control access level, but provides other functionality
class Person {
  public String name = "John";   // Public - accessible everywhere
  private int age = 30;          // Private - only accessible inside this class
}

public class Main {
  public static void main(String[] args) {
    Person p = new Person();
    System.out.println(p.name);   // Works fine
    System.out.println(p.age);    // Error: age has private access in Person
  }
}