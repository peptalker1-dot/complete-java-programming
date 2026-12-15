// super to access an attribute from the parent class if they have an attribute with the same name:
//super() to call the constructor of the parent class. This is especially useful for reusing initialization code.
//Call Parent Constructor
class Animal {
  Animal() {
    System.out.println("Animal is created");
  }
}

class Dog extends Animal {
  Dog() {
    super(); // Call parent constructor
    System.out.println("Dog is created");
  }
}

public class Main2{
  public static void main(String[] args) {
    Dog myDog = new Dog();
  }
}