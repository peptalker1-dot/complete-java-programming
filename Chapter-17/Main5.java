/*
Producer-Consumer Problem
This is a classic multithreading interview problem.
Imagine an online shopping application:
- Producer: Places orders into a queue.
- Consumer: Processes orders from the queue.
A producer should wait when the queue is full, and a consumer should wait when it is empty.
Java's BlockingQueue makes this easier.
*/
import java.util.concurrent.*;

public class Main5 {

    public static void main(String[] args) {

        BlockingQueue<Integer> queue =
            new ArrayBlockingQueue<>(3);

        Thread producer = new Thread(() -> {

            try {
                for (int i = 1; i <= 5; i++) {

                    queue.put(i);

                    System.out.println(
                        "Produced: " + i
                    );
                }

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        Thread consumer = new Thread(() -> {

            try {
                for (int i = 1; i <= 5; i++) {

                    int value = queue.take();

                    System.out.println(
                        "Consumed: " + value
                    );
                }

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        producer.start();
        consumer.start();
    }
}