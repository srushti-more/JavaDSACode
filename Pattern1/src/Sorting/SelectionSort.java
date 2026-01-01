package Sorting;
import java.util.*;

//pick the smallest from the unsorted array and put it at the beginning.
public class SelectionSort {
	
	public static void SelectionSortEx(int arr[]) {
		for(int i=0 ; i<arr.length-1 ; i++) {
			int minposition=i;
			//loop for finding minimum
			for(int j=i+1 ; j<arr.length;j++) {
				if(arr[minposition] > arr[j]) {
					minposition = j;
				}
			}
			//swapping 
			int temp = arr[minposition];
			arr[minposition] = arr[i];
			arr[i] = temp;
		}
	}
	
	public static void print(int arr[]) {
		for(int i=0 ; i<arr.length ; i++) {
			System.out.print(arr[i] + " ");
		}
		System.out.println();
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[] = {5,4,1,3,2};
		SelectionSortEx(arr);
		print(arr);
	}

}
