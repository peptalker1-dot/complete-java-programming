/*
Synchronization ensures that only one thread at a time executes a particular synchronized section for the same monitor object.
*/

class BankAccount {

    private int balance = 1000;

    public synchronized void withdraw(int amount) {

        if (balance >= amount) {

            System.out.println(
                Thread.currentThread().getName()
                + " is withdrawing " + amount
            );

            balance -= amount;

            System.out.println(
                "Remaining balance: " + balance
            );

        } else {

            System.out.println(
                Thread.currentThread().getName()
                + " : Insufficient balance"
            );
        }
    }

    public synchronized int getBalance() {
        return balance;
    }
}

public class Main3 {

    public static void main(String[] args)
            throws InterruptedException {

        BankAccount account = new BankAccount();

        Thread t1 = new Thread(
            () -> account.withdraw(700), "Customer-1"
        );

        Thread t2 = new Thread(
            () -> account.withdraw(700), "Customer-2"
        );

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println(
            "Final Balance: " + account.getBalance()
        );
    }
}
