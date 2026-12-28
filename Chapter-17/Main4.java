/*
Atomic Variables
Suppose you want multiple threads to increment a counter safely.
One option is synchronized. Another is atomic classes.
Java provides AtomicInteger.
*/
import java.util.concurrent.atomic.AtomicInteger;

public class Main4 {

    static AtomicInteger count =
        new AtomicInteger(0);

    public static void main(String[] args)
            throws InterruptedException {

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                count.incrementAndGet();
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                count.incrementAndGet();
            }
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println(count.get());
    }
}