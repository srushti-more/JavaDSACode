package twoDarray;
import java.util.*;

public class creation_of_2DArray {
	
	 public static boolean Search(int matrix[][] ,int key) {
		 for(int i = 0 ; i < matrix.length ; i++) {
				for(int j = 0 ; j < matrix[0].length ; j++) {
					if(matrix[i][j] == key) {
						System.out.println("Element found at cell (" + i + "," + j + ")");
						return true;
					}
				}
			}
		 System.out.println("Element not found");
		return false;
	 }
	 
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int matrix[][] = new int[3][3];
//		int a = matrix.length , b = matrix[0].length;
		int n = 3 , m = 3;
		System.out.println("Enter " + n*m + " integers to insert in matrix");
		//input
		for(int i = 0 ; i < n ; i++) {
			for(int j = 0 ; j < m ; j++) {
				matrix[i][j] = sc.nextInt();
			}
		}
		
		//output
		for(int i = 0 ; i < n ; i++) {
			for(int j = 0 ; j < m ; j++) {
				System.out.print(matrix[i][j] + " ");
			}
			System.out.println();
		}
		
		Search(matrix , 1);
	}
	 
}
