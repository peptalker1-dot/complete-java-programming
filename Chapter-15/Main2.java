/*
The most important concept: Race Condition
Now we enter the actual advanced part.

Imagine a bank account with ₹1,000.

Two threads simultaneously withdraw ₹700.

Expected behaviour:
- One transaction succeeds.
- The second transaction fails.
- Balance should never become negative.
But without proper synchronization, both threads might read the old balance before either updates it.

This is called a Race Condition.


*/

class BankAccount {

    private int balance = 1000;

    public void withdraw(int amount) {

        if (balance >= amount) {

            System.out.println(
                Thread.currentThread().getName()
                + " is processing withdrawal"
            );

            balance -= amount;

            System.out.println(
                "Remaining balance: " + balance
            );

        } else {

            System.out.println("Insufficient balance");
        }
    }

    public int getBalance() {
        return balance;
    }
}

public class Main2 {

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
