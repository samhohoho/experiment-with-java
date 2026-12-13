package lab.performance_experiment;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 -XX:+HeapDumpOnOutOfMemoryError
 -XX:HeapDumpPath=./heapdumps/
 -Xmx500m
 -Xlog:gc*:file=./gc-logs/memory-leak.log
 -XX:StartFlightRecording=filename=./recordings/memory_leak.jfr,dumponexit=true
 */

/**
 * jstat -gcutil 53692 1000
 *   S0     S1     E      O      M     CCS    YGC     YGCT     FGC    FGCT     CGC    CGCT       GCT
 *      -      -  42.55   0.00      -      -      0     0.000     0     0.000     0     0.000     0.000
 *      -      -  42.55   0.00      -      -      0     0.000     0     0.000     0     0.000     0.000
 *      -      -  42.55   0.00      -      -      0     0.000     0     0.000     0     0.000     0.000
 *      -      -  42.55   0.00      -      -      0     0.000     0     0.000     0     0.000     0.000
 *      -      -  42.55   0.00      -      -      0     0.000     0     0.000     0     0.000     0.000
 *      -      -  42.55   0.00      -      -      0     0.000     0     0.000     0     0.000     0.000
 *      -      -  42.55   0.00      -      -      0     0.000     0     0.000     0     0.000     0.000
 *      -      -   0.00  99.83  95.93  80.34     13     0.112     5     0.316     0     0.000     0.428
 */

/**
 * vmstat 1
 * procs -----------memory---------- ---swap-- -----io---- -system-- -------cpu-------
 *  r  b   swpd   free   buff  cache   si   so    bi    bo   in   cs us sy id wa st gu
 *  0  0      0 46377088 1296004 6161136 0   0   296   434 2943    2  1  1 99  0  0  0
 *  2  0      0 46379120 1296004 6161160 0   0     0     0 2390 3114  1  1 99  0  0  0
 *  0  0      0 46381676 1296012 6161160 0   0     0   120 8850 14847 4  1 95  0  0  0
 * 10  0      0 46390388 1296012 6161164 0   0     0     0 2987 4894  1  1 98  0  0  0
 *  9  0      0 45241016 1296012 6796592 0   0  6300     0 11826 17514 36 3 61 0  0  0
 *  6  0      0 45722936 1296020 6894280 0   0   144  1224 13248 25560 16 3 82 0  0  0
 *  0  0      0 45703132 1296020 6894080 0   0     0     0 3504 5915  5  1 94  0  0  0
 *  3  0      0 45678584 1296020 6915900 0   0 21144     0 4662 7431  3  1 96  0  0  0
 *  0  0      0 45682796 1296020 6915904 0   0     0     0 2927 3954  2  1 97  0  0  0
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
