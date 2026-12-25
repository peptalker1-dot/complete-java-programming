/*

PHASE 2 — Creating Threads in Java
Java provides several approaches.
Method 1: Extending Thread class
*/
class MyThread extends Thread {

    @Override
    public void run() {
        System.out.println("Thread is running");
    }
}

public class Main4 {

    public static void main(String[] args) {

        MyThread t1 = new MyThread();

        t1.start();
    }
}