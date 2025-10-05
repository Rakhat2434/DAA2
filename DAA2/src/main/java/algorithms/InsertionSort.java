package algorithms;

import metrics.PerformanceTracker;

public class InsertionSort {
    private PerformanceTracker tracker;

    public InsertionSort() {
        this.tracker = new PerformanceTracker("InsertionSort");
    }

    public InsertionSort(PerformanceTracker tracker) {
        this.tracker = tracker;
    }

    public void sort(int[] arr) {
        if (arr == null) {
            throw new IllegalArgumentException("Array cannot be null");
        }

        if (arr.length <= 1) {
            return;
        }

        tracker.startTimer();
        tracker.recordMemoryAllocation(0);

        optimizedInsertionSort(arr);

        tracker.stopTimer();
    }

    private void optimizedInsertionSort(int[] arr) {
        int n = arr.length;

        for (int i = 1; i < n; i++) {
            int key = arr[i];
            tracker.incrementArrayAccess();

            if (key >= arr[i - 1]) {
                tracker.incrementComparison();
                continue;
            }

            int insertPos = binarySearchInsertPosition(arr, 0, i - 1, key);

            shiftElements(arr, insertPos, i);

            arr[insertPos] = key;
            tracker.incrementArrayAccess();
            tracker.incrementSwap();
        }
    }

    private int binarySearchInsertPosition(int[] arr, int left, int right, int key) {
        while (left <= right) {
            tracker.incrementComparison();
            int mid = left + (right - left) / 2;

            tracker.incrementArrayAccess();
            if (arr[mid] > key) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }

    private void shiftElements(int[] arr, int start, int end) {
        for (int i = end; i > start; i--) {
            arr[i] = arr[i - 1];
            tracker.incrementArrayAccess();
            tracker.incrementArrayAccess();
            tracker.incrementSwap();
        }
    }

    public void standardSort(int[] arr) {
        if (arr == null) {
            throw new IllegalArgumentException("Array cannot be null");
        }

        if (arr.length <= 1) {
            return;
        }

        tracker.startTimer();

        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;

            tracker.incrementArrayAccess();

            while (j >= 0 && arr[j] > key) {
                tracker.incrementComparison();
                tracker.incrementArrayAccess();

                arr[j + 1] = arr[j];
                tracker.incrementArrayAccess();
                tracker.incrementSwap();
                j--;
            }

            if (j >= 0) {
                tracker.incrementComparison();
            }

            arr[j + 1] = key;
            tracker.incrementArrayAccess();
        }

        tracker.stopTimer();
    }

    public PerformanceTracker getTracker() {
        return tracker;
    }

    public void resetTracker() {
        tracker.reset();
    }
}