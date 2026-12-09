import java.util.concurrent.locks.ReentrantLock;
public class ReentrantLockDemo {

	static class SharedResource {

        private final ReentrantLock lock = new ReentrantLock();

        public void performTask(String threadName) {

            lock.lock();

            try {
                System.out.println(threadName + " acquired the lock.");

                for (int i = 1; i <= 3; i++) {
                    System.out.println(threadName + " is working: " + i);
                }

            } finally {
                System.out.println(threadName + " released the lock.");
                lock.unlock();
            }
        }
    }

    public static void main(String[] args) {

        SharedResource resource = new SharedResource();

        Thread t1 = new Thread(() ->
            resource.performTask("Thread 1")
        );

        Thread t2 = new Thread(() ->
            resource.performTask("Thread 2")
        );

        t1.start();
        t2.start();
    }

	}


