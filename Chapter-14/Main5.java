//Method 3: Using Lambda Expressions
public class Main5 {

    public static void main(String[] args) {

        Thread t1 = new Thread(() -> {
            System.out.println("Thread 1");
        });

        Thread t2 = new Thread(() -> {
            System.out.println("Thread 2");
        });

        t1.start();
        t2.start();
    }
}