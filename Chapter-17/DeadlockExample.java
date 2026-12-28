//Deadlock occurs when two or more threads wait indefinitely for locks held by each other.
public class DeadlockExample {

    static final Object lock1 = new Object();
    static final Object lock2 = new Object();

    public static void main(String[] args) {

        Thread t1 = new Thread(() -> {

            synchronized (lock1) {

                System.out.println("Thread 1 has lock1");

                synchronized (lock2) {
                    System.out.println("Thread 1 has lock2");
                }
            }
        });

        Thread t2 = new Thread(() -> {

            synchronized (lock2) {

                System.out.println("Thread 2 has lock2");

                synchronized (lock1) {
                    System.out.println("Thread 2 has lock1");
                }
            }
        });

        t1.start();
        t2.start();
    }
}