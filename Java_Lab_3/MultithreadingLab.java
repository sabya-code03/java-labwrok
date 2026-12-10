// 2.1: Runnable Interface
class NumberPrinter implements Runnable {
    public void run() {
        try {
            for (int i = 1; i <= 5; i++) {
                System.out.println("Runnable: " + i);
                Thread.sleep(500);
            }
        } catch (InterruptedException e) {}
    }
}

// 2.2: Extending Thread Class
class CustomThread extends Thread {
    public CustomThread(String name) { super(name); }
    public void run() {
        System.out.println(getName() + " is running.");
    }
}

// 2.3: Synchronization
class SharedPrinter {
    synchronized void printData(String data) {
        System.out.println("Printing: " + data);
    }
}

// 2.4: Inter-Thread Communication
class BoundedBuffer {
    private int data;
    private boolean hasData = false;

    public synchronized void produce(int value) throws InterruptedException {
        while (hasData) wait();
        data = value;
        hasData = true;
        System.out.println("Produced: " + value);
        notify();
    }

    public synchronized void consume() throws InterruptedException {
        while (!hasData) wait();
        System.out.println("Consumed: " + data);
        hasData = false;
        notify();
    }
}

public class MultithreadingLab {
    public static void main(String[] args) throws InterruptedException {
        // 2.1
        Thread t1 = new Thread(new NumberPrinter());
        t1.start();

        // 2.2
        CustomThread t2 = new CustomThread("ChildThread-1");
        t2.start();

        // 2.5: Lifecycle Control
        System.out.println("Is t2 alive? " + t2.isAlive());
        t1.join();
        t2.join();
        System.out.println("Main thread finished waiting.");
    }
}