/*
start()	run()
Starts a new thread of execution	Executes as an ordinary method call
JVM schedules the new thread	No new thread is created by calling run()
Executes run() on the new thread	Executes on the calling thread

*/
public class Main6 {

    public static void main(String[] args) {

        Thread t1 = new Thread(() -> {
            System.out.println(
                Thread.currentThread().getName()
            );
        });

        t1.run();   // Executes on main thread

        t1.start(); // Executes on another thread
    }
}