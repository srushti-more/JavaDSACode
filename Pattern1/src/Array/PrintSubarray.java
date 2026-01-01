package Array;

public class PrintSubarray {
	public static void Subarray(int numbers[]) {
		int ts=0;
		for(int i=0 ; i<numbers.length ; i++) {
			for(int j=i ; j<numbers.length ; j++) {
				for(int k=i ; k<=j ; k++) {
					System.out.print(numbers[k] + " ");
				}
				ts++;
				System.out.println();
			}
			System.out.println();
		}
		System.out.println("Total subarrays : " + ts);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int array[] = {1,2,3,4,5,6};
		Subarray(array);

	}
}
