package lab.performance_experiment;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.logging.Logger;

/**
 -XX:StartFlightRecording=filename=./recordings/deadlock.jfr,dumponexit=true
 */

public class Deadlock {
    public static List<Integer> listA = new ArrayList<>();
    public static List<Integer> listB = new ArrayList<>();
    public static void main(String[] args) {
        new Producer("_Producer").start();
        new Consumer("_Consumer").start();
    }

    public static class Consumer extends Thread {
        private Logger log = Logger.getLogger(Consumer.class.getName());
        public Consumer(String name) {
            super(name);
        }
        @Override
        public void run() {
            while (true) {
                synchronized (Deadlock.listA) {

                    synchronized (Deadlock.listB) {
                        work();
                    }
                }
            }
        }
        private void work() {
            if (Deadlock.listA.size() > 0) {
                int x = Deadlock.listA.get(0);
                Deadlock.listA.remove(0);
                log.info("Consumer " + Thread.currentThread().getName() + " removed value " + x + " from list A");
            } else {
                int x = Deadlock.listB.get(0);
                Deadlock.listB.remove(0);
                log.info("Consumer " + Thread.currentThread().getName() + " removed value " + x + " from list B");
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
                synchronized (Deadlock.listB) {

                    synchronized (Deadlock.listA) {
                        work(r);
                    }
                }
            }
        }
        private void work(Random r) {
            if (Deadlock.listB.size() < 100) {
                int x = r.nextInt();
                Deadlock.listB.add(x);
                log.info("Producer " + Thread.currentThread().getName() + " added value " + x + " to list B");
            } else {
                int x = r.nextInt();
                Deadlock.listB.add(x);
                log.info("Producer " + Thread.currentThread().getName() + " added value " + x + " to list A");
            }
        }
    }
}
