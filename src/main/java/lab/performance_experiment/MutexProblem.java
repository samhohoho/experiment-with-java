package lab.performance_experiment;

import java.io.IOException;

public class MutexProblem {
    public static void main(String[] args) throws InterruptedException, IOException {
        ThreadGroup threadGroup = new ThreadGroup("Workers");
        Thread.sleep(2000);
        Thread[] threads;
        threads = new Thread[20];
        for (int i = 0; i < threads.length; i++) {
            threads[i] = new Thread(threadGroup, new Worker(i, 30_000_000), "Worker Thread " + i);
            threads[i].setDaemon(true);
            System.out.println("Starting " + threads[i].getName() + "...");
            threads[i].start();
        }
        System.out.println("...all prepared!");
        System.out.println("Press <enter> to quit!");
        System.out.flush();
        System.in.read();
    }

    public static class Logger {
        private static Logger myInstance = new Logger();

        public static Logger getLogger() {
            return myInstance;
        }

        public synchronized void log(String text) {
//            LogEvent event = new LogEvent(text);
//            event.begin();
            // Do logging here
            // Write the text to a database or similar...
            try {
                // Simulate that this takes a little while.
                Thread.sleep(200);
            } catch (InterruptedException e) {
                // Don't care.
            }
//            event.end();
//            event.commit();
        }
    }

    public static class Worker implements Runnable {
        public final static Logger LOGGER = Logger.getLogger();
        private final int id;
        private final int loopCount;

        public Worker(int id, int loopCount) {
            this.id = id;
            this.loopCount = loopCount;
        }

        @Override
        public void run() {
            while (true) {
//                WorkEvent event = new WorkEvent();
//                event.begin();
                int x = 1;
                int y = 1;
                for (int i = 1; i < loopCount; i++) {
                    x += 1;
                    y = y % (this.loopCount + 3);
                    if (x % (this.loopCount + 4) == 0 || y == 0) {
                        System.out.println("Should not happen");
                    }
                }
//                event.end();
//                event.commit();
                LOGGER.log("Worker " + id + " reporting work done");
                Thread.yield();
            }
        }
    }
}
