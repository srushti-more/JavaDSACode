package Array;

import java.util.*;

public class Sort_Rotate_Search {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        System.out.println("Enter no. of elements of array:");
        int n = scan.nextInt();
        int[] arr = new int[n];
        
        System.out.println("Enter individual elements of array : ");
        for (int i = 0; i < n; i++) {
            arr[i] = scan.nextInt();
        }

        // 1. Create an Integer array so Collections.rotate works
        Integer[] sorted = new Integer[n];
        
        for (int i = 0; i < n; i++) {
            sorted[i] = arr[i];
        }

        // 2. Sort the array
        Arrays.sort(sorted); 
        System.out.println("Sorted array: " + Arrays.toString(sorted));

        // 3. Rotate the array
        int rotations = 3;
        // Arrays.asList on an Integer[] creates a List<Integer>, allowing rotation
        Collections.rotate(Arrays.asList(sorted), rotations);
        System.out.println("Rotated array: " + Arrays.toString(sorted));

        // Update the original 'arr' to the rotated version for searching
        for (int i = 0; i < n; i++) {
            arr[i] = sorted[i];
        }

        System.out.println("Enter target element to search : ");
        int key = scan.nextInt();

        int result = searchRotated(arr, key);
        if (result != -1) {
            System.out.println("The target element is found at index : " + result);
        } else {
            System.out.println("ELEMENT NOT FOUND ");
        }
        
        scan.close();
    }

    // Corrected Binary Search for Rotated Sorted Array
    public static int searchRotated(int[] arr, int key) { 
        int low = 0;
        int high = arr.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] == key) {
                return mid;
            }

            // Identify which half is sorted 
            if (arr[low] <= arr[mid]) { 
                // Left half is sorted 
                if (key >= arr[low] && key < arr[mid]) { 
                    high = mid - 1; // Key is in the left half 
                } else { 
                    low = mid + 1;  // Key is in the right half 
                } 
            } else { 
                // Right half is sorted 
                if (key > arr[mid] && key <= arr[high]) { 
                    low = mid + 1;  // Key is in the right half 
                } else { 
                    high = mid - 1; // Key is in the left half 
                } 
            } 
        } 
        return -1;
    }
}