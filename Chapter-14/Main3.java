/*
Multithreaded execution
Multithreaded execution runs multiple threads—lightweight execution units inside a single process—concurrently or 
in parallel so a program can overlap work and better use CPU core


*/
public class Main3 {

    public static void main(String[] args) {

        Thread t1 = new Thread(() ->
            System.out.println("Task 1")
        );

        Thread t2 = new Thread(() ->
            System.out.println("Task 2")
        );

        Thread t3 = new Thread(() ->
            System.out.println("Task 3")
        );

        t1.start();
        t2.start();
        t3.start();
    }
}