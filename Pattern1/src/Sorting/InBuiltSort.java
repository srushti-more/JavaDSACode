package Sorting;
import java.util.Collections;
import java.util.Arrays;

public class InBuiltSort {

	public static void printArr(int[] arr) {
		for(int i = 0 ; i<arr.length ; i++) {
			System.out.print(arr[i] + " ");
		}
		System.out.println();
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[] = {5,8,1,6,0};
		
		//Inbuilt Sort
		Arrays.sort(arr);
		printArr(arr);
		//Reverse Order 
	}

}
