package Array;

public class KadanesAlgortihm {
//Kadane's Algorithm state that when there is unfavourable condition in array like , if we have 2 positive numbers the 
//result will be positive number , but if there is 1 small positive number and 1 big negative number the result will be 
//negative which is unfavorable situation so in this case kadane's algorithm says that take 0 instead of negative value 
//for result.

	public static void kadanes(int array[]) {
		int ms = Integer.MIN_VALUE;
		int cs = 0;
		
		for(int i =0 ; i <array.length ; i++) {
			cs = cs + array[i];
			if(cs<ms) {
				cs = 0;
			}
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int array[] = {1,-2,6,-1,3};
		kadanes(array);
	}

}
