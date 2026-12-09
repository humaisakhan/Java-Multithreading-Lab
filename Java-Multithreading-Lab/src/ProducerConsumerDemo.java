
public class ProducerConsumerDemo {

	static class Buffer {
        private int data;
        private boolean available = false;

        public synchronized void produce(int value)
                throws InterruptedException {

            while (available) {
                wait();
            }

            data = value;
            available = true;

            System.out.println("Producer produced: " + data);

            notifyAll();
        }

        public synchronized int consume()
                throws InterruptedException {

            while (!available) {
                wait();
            }

            int value = data;
            available = false;

            System.out.println("Consumer consumed: " + value);

            notifyAll();

            return value;
        }
    }

    public static void main(String[] args) {

        Buffer buffer = new Buffer();

        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) {
                    buffer.produce(i);
                    Thread.sleep(500);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        Thread consumer = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) {
                    buffer.consume();
                    Thread.sleep(700);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        producer.start();
        consumer.start();
    }

	}


