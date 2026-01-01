package Array;
import java.util.*;

public class ArrayExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int numbers[] = {2 , 4 , 99 , 63 , 87 , 244 , 76 , 83};
		int key = 100;
		
		
		long starttime = System.nanoTime();
		int index = linearSearch(numbers , key);
		long endtime = System.nanoTime();
		long Duration = endtime - starttime;
		if(index == -1) {
			System.out.println("NOT FOUND");
		} else {
			System.out.println("Key element is at index : " + index);
		}
		
		
		System.out.println("time taken for linear search: " + Duration + " nanoseconds");

	}
	
	public static int linearSearch(int arr[] , int key) {
		for(int i=0 ; i<arr.length ; i++) {
			if(arr[i] == key) {
				return i;
			}
		}
		
		return -1;
		
	}
}
