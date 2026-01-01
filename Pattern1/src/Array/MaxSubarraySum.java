package Array;
import java.util.*;

//Brute Force(Basic method to solve this question.
//Time complexity of this code is O(n3) which is a Bad Time complexity , we can write more optimized code which is Prefix Sum.
public class MaxSubarraySum {
	public static void MAxSumSubarray(int numbers[]) {
		int currSum = 0;
		int maxSum = Integer.MIN_VALUE;
		for(int i=0 ; i<numbers.length ; i++) {
			for(int j=i ; j<numbers.length ; j++) {
				int currSum1=0;
				for(int k=i ; k<=j ; k++) {
				currSum1 += numbers[k];
				}
				System.out.println(currSum1);
				if(maxSum < currSum1) {
					maxSum = currSum1;
				}
			}
		}
		System.out.println("Maximum subarrays : " + maxSum);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int array[] = {1,-2,6,-1,3};
		MAxSumSubarray(array);
	}
}

