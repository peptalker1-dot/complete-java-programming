/*
Synchronized block vs synchronized method
You can synchronize an entire method or only a particular block.
1.Synchronized method
2.Synchronised Block 
Difference:
- Synchronized method locks the entire method.
- Synchronized block locks only the specified section.
- Blocks provide finer control over synchronization.
In larger applications, avoid locking more code than necessary


*/
public synchronized void deposit(int amount) {
    balance += amount;
}
public void deposit(int amount) {

    synchronized (this) {
        balance += amount;
    }
}