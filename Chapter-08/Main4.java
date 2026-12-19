//In inner class can be private or protected. If you don't want outside objects to access the inner class, declare the class as private:
class OuterClass {
  int x = 10;

  private class InnerClass {
    int y = 5;
  }
}

public class Main4 {
  public static void main(String[] args) {
    OuterClass myOuter = new OuterClass();
    OuterClass.InnerClass myInner = myOuter.new InnerClass();
    System.out.println(myInner.y + myOuter.x);
  }
}
