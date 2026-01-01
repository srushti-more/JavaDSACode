package Array;
import java.util.*;

public class ReverseArray {

	public static void reverse(int number[]) {
		int start = 0 ; int end = number.length - 1;
		
		while(start < end) {
			int temp = number[start];
			number[start] = number[end];
			number[end] = temp;
			
			start++;
			end--;
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int numbers[] = {2,4,6,8,10};
		reverse(numbers);
		for(int i=0 ; i<numbers.length ; i++) {
			System.out.print(numbers[i] + " ");
		}
		System.out.println();
	}

}
