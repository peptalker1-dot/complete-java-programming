/*
9. Volatile keyword
This is a very important interview topic.
The volatile keyword provides visibility guarantees between threads.

*/
class SharedData {

    boolean running = true;

    void stop() {
        running = false;
    }
}

class SharedData {

    volatile boolean running = true;

    void stop() {
        running = false;
    }

    void work() {

        while (running) {
            // Performing work
        }

        System.out.println("Stopped");
    }
}

public class Main5{

    public static void main(String[] args)
            throws InterruptedException {

        SharedData data = new SharedData();

        Thread worker = new Thread(data::work);

        worker.start();

        Thread.sleep(1000);

        data.stop();

        worker.join();
    }
}
