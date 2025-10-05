package metrics;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

public class PerformanceTracker {
    private String algorithmName;
    private long comparisons;
    private long swaps;
    private long arrayAccesses;
    private long memoryAllocations;
    private long startTime;
    private long endTime;
    private List<PerformanceRecord> records;

    public PerformanceTracker(String algorithmName) {
        this.algorithmName = algorithmName;
        this.records = new ArrayList<>();
        reset();
    }

    public void reset() {
        comparisons = 0;
        swaps = 0;
        arrayAccesses = 0;
        memoryAllocations = 0;
        startTime = 0;
        endTime = 0;
    }

    public void startTimer() {
        startTime = System.nanoTime();
    }

    public void stopTimer() {
        endTime = System.nanoTime();
    }

    public void incrementComparison() {
        comparisons++;
    }

    public void incrementSwap() {
        swaps++;
    }

    public void incrementArrayAccess() {
        arrayAccesses++;
    }

    public void recordMemoryAllocation(long bytes) {
        memoryAllocations += bytes;
    }

    public long getElapsedTimeNanos() {
        return endTime - startTime;
    }

    public double getElapsedTimeMillis() {
        return (endTime - startTime) / 1_000_000.0;
    }

    public long getComparisons() {
        return comparisons;
    }

    public long getSwaps() {
        return swaps;
    }

    public long getArrayAccesses() {
        return arrayAccesses;
    }

    public long getMemoryAllocations() {
        return memoryAllocations;
    }

    public void recordRun(int inputSize, String inputType) {
        PerformanceRecord record = new PerformanceRecord(
                algorithmName,
                inputSize,
                inputType,
                getElapsedTimeNanos(),
                comparisons,
                swaps,
                arrayAccesses,
                memoryAllocations
        );
        records.add(record);
    }

    public void exportToCSV(String filename) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            writer.println("Algorithm,InputSize,InputType,TimeNanos,Comparisons,Swaps,ArrayAccesses,MemoryBytes");

            for (PerformanceRecord record : records) {
                writer.println(record.toCSV());
            }
        }
    }

    public void printSummary() {
        System.out.println("Performance Summary: " + algorithmName);
        System.out.printf("Time: %.3f ms%n", getElapsedTimeMillis());
        System.out.printf("Comparisons: %d%n", comparisons);
        System.out.printf("Swaps: %d%n", swaps);
        System.out.printf("Array Accesses: %d%n", arrayAccesses);
    }

    public List<PerformanceRecord> getRecords() {
        return new ArrayList<>(records);
    }

    public static class PerformanceRecord {
        String algorithm;
        int inputSize;
        String inputType;
        long timeNanos;
        long comparisons;
        long swaps;
        long arrayAccesses;
        long memoryBytes;

        public PerformanceRecord(String algorithm, int inputSize, String inputType,
                                 long timeNanos, long comparisons, long swaps,
                                 long arrayAccesses, long memoryBytes) {
            this.algorithm = algorithm;
            this.inputSize = inputSize;
            this.inputType = inputType;
            this.timeNanos = timeNanos;
            this.comparisons = comparisons;
            this.swaps = swaps;
            this.arrayAccesses = arrayAccesses;
            this.memoryBytes = memoryBytes;
        }

        public String toCSV() {
            return String.format("%s,%d,%s,%d,%d,%d,%d,%d",
                    algorithm, inputSize, inputType, timeNanos,
                    comparisons, swaps, arrayAccesses, memoryBytes);
        }

        public int getInputSize() { return inputSize; }
        public long getTimeNanos() { return timeNanos; }
        public long getComparisons() { return comparisons; }
    }
}