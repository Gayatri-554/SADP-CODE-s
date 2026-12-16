// Thread-safe Singleton using double-checked locking
class Singleton {
    private static volatile Singleton instance;

    private Singleton() {
        System.out.println("Singleton object created by " + Thread.currentThread().getName());
    }

    public static Singleton getInstance() {
        if (instance == null) {                    // first check (no lock)
            synchronized (Singleton.class) {
                if (instance == null) {            // second check (with lock)
                    instance = new Singleton();
                }
            }
        }
        return instance;
    }
}

class SingletonTask implements Runnable {
    @Override
    public void run() {
        Singleton s = Singleton.getInstance();
        System.out.println(Thread.currentThread().getName()
                + " got instance with hash code " + System.identityHashCode(s));
    }
}

public class SingletonMultithreading {
    public static void main(String[] args) throws InterruptedException {
        Thread[] threads = new Thread[5];
        for (int i = 0; i < threads.length; i++) {
            threads[i] = new Thread(new SingletonTask(), "Thread-" + (i + 1));
        }
        for (Thread t : threads) t.start();
        for (Thread t : threads) t.join();
        System.out.println("All threads used the same Singleton instance (same hash code).");
    }
}
