package Array;

public class LargestNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int array[] = {1 , 9 , 30 , 50 , 44 , 6};
		System.out.println("The largest number in array is: " + largest(array));
	}
	
	public static int largest(int number[]) {
		int largest = Integer.MIN_VALUE; //Minus infinity
		int smallest = Integer.MAX_VALUE; //plus infinity
		for(int i = 0 ; i<number.length ; i++) {
			if(largest<number[i]) {
				largest = number[i];
			}
			if(smallest > number[i]) {
				smallest = number[i];
			}
		}
		System.out.println("The smallest number in array is:" + smallest);
		return largest;
		}
}

//Time complexity of this code is Big O of n ; 