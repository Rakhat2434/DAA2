package cli;

import algorithms.InsertionSort;
import metrics.PerformanceTracker;
import java.util.Random;

public class BenchmarkRunner {
    private static final int[] TEST_SIZES = {100, 1000, 10000, 100000};
    private static final String[] INPUT_TYPES = {"random", "sorted", "reverse", "nearly-sorted"};

    public static void main(String[] args) {
        System.out.println("Insertion Sort Benchmark Suite");
        System.out.println("================================");

        if (args.length > 0 && args[0].equals("--help")) {
            printUsage();
            return;
        }

        runFullBenchmark();
    }

    private static void printUsage() {
        System.out.println("Usage: java cli.BenchmarkRunner [options]");
        System.out.println("Options:");
        System.out.println("  --help              Show this help message");
        System.out.println("  (no args)           Run full benchmark suite");
    }

    private static void runFullBenchmark() {
        PerformanceTracker tracker = new PerformanceTracker("InsertionSort");
        InsertionSort sorter = new InsertionSort(tracker);

        for (int size : TEST_SIZES) {
            for (String type : INPUT_TYPES) {
                System.out.printf("Testing %s array of size %d...%n", type, size);

                int[] arr = generateArray(size, type);

                sorter.resetTracker();
                sorter.sort(arr);

                if (!isSorted(arr)) {
                    System.err.println("ERROR: Array not properly sorted!");
                }

                tracker.recordRun(size, type);
                tracker.printSummary();

                if (size >= 10000) {
                    System.gc();
                }
            }
        }

        try {
            String filename = "performance_results.csv";
            tracker.exportToCSV(filename);
            System.out.println("Results exported to: " + filename);
        } catch (Exception e) {
            System.err.println("Error exporting results: " + e.getMessage());
        }
    }

    private static int[] generateArray(int size, String type) {
        int[] arr = new int[size];
        Random rand = new Random(42);

        switch (type) {
            case "random":
                for (int i = 0; i < size; i++) {
                    arr[i] = rand.nextInt(size * 10);
                }
                break;

            case "sorted":
                for (int i = 0; i < size; i++) {
                    arr[i] = i;
                }
                break;

            case "reverse":
                for (int i = 0; i < size; i++) {
                    arr[i] = size - i;
                }
                break;

            case "nearly-sorted":
                for (int i = 0; i < size; i++) {
                    arr[i] = i;
                }
                int swaps = size / 20;
                for (int i = 0; i < swaps; i++) {
                    int idx1 = rand.nextInt(size);
                    int idx2 = rand.nextInt(size);
                    int temp = arr[idx1];
                    arr[idx1] = arr[idx2];
                    arr[idx2] = temp;
                }
                break;
        }

        return arr;
    }

    private static boolean isSorted(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < arr[i - 1]) {
                return false;
            }
        }
        return true;
    }
}