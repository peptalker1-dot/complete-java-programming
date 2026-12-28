/*
Callable and Future
What if a thread needs to return a result?
Use Callable instead of Runnable.
*/
import java.util.concurrent.*;

public class Main {

    public static void main(String[] args)
            throws Exception {

        ExecutorService executor =
            Executors.newSingleThreadExecutor();

        Callable<Integer> task = () -> {

            int a = 10;
            int b = 20;

            return a + b;
        };

        Future<Integer> future =
            executor.submit(task);

        Integer result = future.get();

        System.out.println(result);

        executor.shutdown();
    }
}