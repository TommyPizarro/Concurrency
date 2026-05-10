public class ConcurrencyThreads {

    // Tread counts up from 0 to 20.
    private static class CountUp implements Runnable {
        @Override
        public void run() {
            for (int i = 0; i <= 20; i++) {
                System.out.println("Counting up! I'm at: " + i);
                try {
                    Thread.sleep(100); // brief pause so it's readable
                } catch (InterruptedException e) {
                    System.out.println("Count up thread was interrupted.");
                }
            }
        }
    }

    // Thread counts down from 20 to 0.
    private static class CountDown implements Runnable {
        @Override
        public void run() {
            for (int i = 20; i >= 0; i--) {
                System.out.println("Heading back down, now at: " + i);
                try {
                    Thread.sleep(100); // same pause to keep the flow the same thorughout
                } catch (InterruptedException e) {
                    System.out.println("Count down thread was interrupted.");
                }
            }
        }
    }

    public static void main(String[] args) {
        // First thread counts up.
        Thread upThread = new Thread(new CountUp());
        upThread.start();

        try {
            //  first thread finishes before starting the second.
            upThread.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread was interrupted while waiting for count up.");
        }

        // second thread for count down.
        Thread downThread = new Thread(new CountDown());
        downThread.start();

        try {
            downThread.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread was interrupted while waiting for count down.");
        }

        System.out.println("All done with both Java threads!");
    }
}