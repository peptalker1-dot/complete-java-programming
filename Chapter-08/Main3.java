//Java Inner Classes :-> The purpose of nested classes is to group classes that belong together, which makes your code more readable and maintainable.
class OuterClass {
  int x = 10;

  class InnerClass {
    int y = 5;
  }
}

public class Main3 {
  public static void main(String[] args) {
    OuterClass myOuter = new OuterClass();
    OuterClass.InnerClass myInner = myOuter.new InnerClass();
    System.out.println(myInner.y + myOuter.x);
  }
}
