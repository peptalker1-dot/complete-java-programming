/*
ReentrantLock – Advanced Synchronization
Java provides ReentrantLock in java.util.concurrent.locks.

It provides more control than synchronized.

*/
import java.util.concurrent.locks.ReentrantLock;

class BankAccount {

    private int balance = 1000;

    private final ReentrantLock lock =
        new ReentrantLock();

    public void withdraw(int amount) {

        lock.lock();

        try {

            if (balance >= amount) {
                balance -= amount;
                System.out.println(
                    "Balance: " + balance
                );
            } else {
                System.out.println("Insufficient balance");
            }

        } finally {
            lock.unlock();
        }
    }
}