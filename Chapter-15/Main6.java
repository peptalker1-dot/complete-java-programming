/*
AtomicInteger – Thread-safe counters
Java provides atomic classes in java.util.concurrent.atomic.
*/

import java.util.concurrent.atomic.AtomicInteger;

public class Main6 {

    public static void main(String[] args)
            throws InterruptedException {

        AtomicInteger count = new AtomicInteger(0);

        Runnable task = () -> {

            for (int i = 0; i < 10000; i++) {
                count.incrementAndGet();
            }
        };

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println(count.get());
    }
}
