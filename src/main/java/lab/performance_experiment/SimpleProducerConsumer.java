package lab.performance_experiment;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.logging.Logger;

public class SimpleProducerConsumer {
    public static List<Integer> list = new ArrayList<>();

    // Memory leak: Unbounded collection that accumulates items forever
    public static List<Integer> leakedMemory = new ArrayList<>();

    public static void main(String[] args) {
        new Producer("_Producer 1").start();
        new Producer("_Producer 2").start();
        new Consumer("_Consumer 1").start();
        new Consumer("_Consumer 2").start();
    }

    public static class Consumer extends Thread {
        private Logger log = Logger.getLogger(Consumer.class.getName());
        public Consumer(String name) {
            super(name);
        }
        @Override
        public void run() {
            while (true) {
                synchronized (list) {
                    if (list.size() > 0) {
                        list.get(0);
                        list.remove(0);
                    }
                }
            }
        }
    }

    public static class Producer extends Thread {
        private Logger log = Logger.getLogger(Producer.class.getName());
        public Producer(String name) {
            super(name);
        }
        @Override
        public void run() {
            Random r = new Random();
            while (true) {
                synchronized (list) {
                    if (list.size() < 100) {
                        int x = r.nextInt();
                        list.add(x);

                        // Leak happens here: pushing to a list that never shrinks
                        leakedMemory.add(x);
                    }
                }
            }
        }
    }
}
