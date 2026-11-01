package lab.performance_experiment;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 -XX:+HeapDumpOnOutOfMemoryError -XX:HeapDumpPath=./recordings/memory_leak_heapdump.bin
 -Xmx500m
 -Xlog:gc*
 -XX:StartFlightRecording=filename=./recordings/memory_leak.jfr,dumponexit=true
 */

public class MemoryLeak {
    private static List<Product> products = new ArrayList<>();

    public static void main(String[] args) {
        Random r = new Random();
        while (true) {
            Product p = new Product();
            p.setName("Product " + r.nextInt());
            products.add(p);
        }
    }

    public static class Product {
        private String name;
        public String getName() {
            return name;
        }
        public void setName(String name) {
            this.name = name;
        }
    }
}
