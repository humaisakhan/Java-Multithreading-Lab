
public class Main {

	public static void main(String[] args) {
		
		Thread t1 = new Thread(new CalculationThread());
        Thread t2 = new Thread(new LoggingThread());

        try {
            t1.start();
            t1.join();

            t2.start();
            t2.join();

        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }
    }

    static class CalculationThread implements Runnable {

        public void run() {
            for (int i = 1; i <= 5; i++) {
                System.out.println("Calculation: " + (i * i));

                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    System.out.println(e.getMessage());
                }
            }
        }
    }

    static class LoggingThread implements Runnable {

        public void run() {
            for (int i = 1; i <= 5; i++) {
                System.out.println("Logging message: " + i);

                try {
                    Thread.sleep(700);
                } catch (InterruptedException e) {
                    System.out.println(e.getMessage());
                }
            }
        }
	}

}
