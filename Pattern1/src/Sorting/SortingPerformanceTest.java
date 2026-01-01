package Sorting;
import java.util.Scanner;
import java.util.Arrays;
import java.util.Random;

public class SortingPerformanceTest {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of array elements: ");
        int n = scanner.nextInt();

        int[] originalArray = new int[n];
        
        System.out.println("Enter the individual array elements:");
        for (int i = 0; i < n; i++) {
            System.out.print("Element " + (i + 1) + ": ");
            originalArray[i] = scanner.nextInt();
        }

        System.out.println("\nOriginal Array: " + Arrays.toString(originalArray));
        invokeSortAndDisplay("Selection Sort", originalArray, new SelectionSort());
        invokeSortAndDisplay("Bubble Sort", originalArray, new BubbleSort());
        invokeSortAndDisplay("Insertion Sort", originalArray, new InsertionSort());
        invokeSortAndDisplay("Shell Sort", originalArray, new ShellSort());
        invokeSortAndDisplay("Quick Sort", originalArray, new QuickSort());
        invokeSortAndDisplay("Merge Sort", originalArray, new MergeSort());

        scanner.close();
    }

    interface SortAlgorithm {
        void sort(int[] arr);
    }

    private static void invokeSortAndDisplay(String name, int[] original, SortAlgorithm sorter) {
        
        int[] currentArray = Arrays.copyOf(original, original.length);

    
        long startTime = System.nanoTime();
        sorter.sort(currentArray);
        long endTime = System.nanoTime();
        double durationMs = (endTime - startTime) / 1_000_000.0;

     
        System.out.println("\n-------------------------------------");
        System.out.println("Algorithm: " + name);
        System.out.println("Time Taken: " + durationMs + " ms");
        System.out.println("Sorted Array: " + Arrays.toString(currentArray));
    }

    // Selection Sort Implementation:
    
    static class SelectionSort implements SortAlgorithm {
        @Override
        public void sort(int[] arr) {
            int n = arr.length;
            for (int i = 0; i < n - 1; i++) {
                int minIndex = i;
                for (int j = i + 1; j < n; j++) {
                    if (arr[j] < arr[minIndex]) {
                        minIndex = j;
                    }
                }
                int temp = arr[minIndex];
                arr[minIndex] = arr[i];
                arr[i] = temp;
            }
        }
    }

   
     // Bubble Sort Implementation:
    
    static class BubbleSort implements SortAlgorithm {
        @Override
        public void sort(int[] arr) {
            int n = arr.length;
            for (int i = 0; i < n - 1; i++) {
                boolean swapped = false;
                for (int j = 0; j < n - 1 - i; j++) {
                    if (arr[j] > arr[j + 1]) {
                        int temp = arr[j];
                        arr[j] = arr[j + 1];
                        arr[j + 1] = temp;
                        swapped = true;
                    }
                }
                if (!swapped) break;
            }
        }
    }

   
     // Insertion Sort Implementation:
   
    static class InsertionSort implements SortAlgorithm {
        @Override
        public void sort(int[] arr) {
            int n = arr.length;
            for (int i = 1; i < n; i++) {
                int key = arr[i];
                int j = i - 1;
                /* Move elements of arr[0..i-1], that are greater than key, to one position ahead of their current position */
                while (j >= 0 && arr[j] > key) {
                    arr[j + 1] = arr[j];
                    j = j - 1;
                }
                arr[j + 1] = key;
            }
        }
    }

     // Shell Sort Implementation:
    
    static class ShellSort implements SortAlgorithm {
        @Override
        public void sort(int[] arr) {
            int n = arr.length;
        
            for (int gap = n / 2; gap > 0; gap /= 2) {
                for (int i = gap; i < n; i++) {
                    int temp = arr[i];
                    int j;
                    for (j = i; j >= gap && arr[j - gap] > temp; j -= gap) {
                        arr[j] = arr[j - gap];
                    }
                    arr[j] = temp;
                }
            }
        }
    }

     // Quick Sort Implementation:
     
    static class QuickSort implements SortAlgorithm {
        @Override
        public void sort(int[] arr) {
            quickSort(arr, 0, arr.length - 1);
        }

        private void quickSort(int[] arr, int low, int high) {
            if (low < high) {
                int pi = partition(arr, low, high);
                quickSort(arr, low, pi - 1);
                quickSort(arr, pi + 1, high);
            }
        }

        private int partition(int[] arr, int low, int high) {
           
            int pivot = arr[high];
            int i = (low - 1); // index of smaller element

            for (int j = low; j < high; j++) {
                if (arr[j] <= pivot) {
                    i++;
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }

            int temp = arr[i + 1];
            arr[i + 1] = arr[high];
            arr[high] = temp;

            return i + 1;
        }
    }

   
     // Merge Sort Implementation:
    
    static class MergeSort implements SortAlgorithm {
        @Override
        public void sort(int[] arr) {
            mergeSort(arr, arr.length);
        }

        private void mergeSort(int[] arr, int n) {
            if (n < 2) {
                return;
            }
            int mid = n / 2;
            int[] l = new int[mid];
            int[] r = new int[n - mid];

            for (int i = 0; i < mid; i++) {
                l[i] = arr[i];
            }
            for (int i = mid; i < n; i++) {
                r[i - mid] = arr[i];
            }
            mergeSort(l, mid);
            mergeSort(r, n - mid);
            merge(arr, l, r, mid, n - mid);
        }

        private void merge(int[] arr, int[] l, int[] r, int left, int right) {
            int i = 0, j = 0, k = 0;
            while (i < left && j < right) {
                if (l[i] <= r[j]) {
                    arr[k++] = l[i++];
                } else {
                    arr[k++] = r[j++];
                }
            }
            while (i < left) {
                arr[k++] = l[i++];
            }
            while (j < right) {
                arr[k++] = r[j++];
            }
        }
    }
}