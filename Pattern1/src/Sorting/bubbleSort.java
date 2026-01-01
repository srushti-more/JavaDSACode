package Sorting;
import java.util.*;
//large elements come to the end of array by swapping with adjacent elements.
//Time complexity of this code is O(n2). It is not that optimized code because we have more better sorting algorithms.
public class bubbleSort {
	
	public static void BubbleSort(int arr[])
	{
		for(int turn = 0 ; turn<arr.length-1 ; turn++) {
			int swap=0;
			for(int j = 0 ; j<arr.length-1-turn; j++) {
				if(arr[j] > arr[j+1]) {
					//swap
					int temp = arr[j];
					arr[j] = arr[j+1];
					arr[j+1] = temp;
					swap++;
				}
			}
		}
	}
	
	public static void printArr(int arr[]) {
		for(int i=0 ; i<arr.length ; i++) {
			System.out.print(arr[i] + " ");
		}
		System.out.println();
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[] = {5,3,1,2,4};
		BubbleSort(arr);
		printArr(arr);
	}

}
