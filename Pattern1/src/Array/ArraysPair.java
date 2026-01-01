package Array;
import java.util.*;

public class ArraysPair {

	public static void pairs(int num[]) {
		int tp=0;
		for(int i=0 ; i<num.length ; i++) {
			int curr = num[i]; //1,2,4,4,5,6
			for(int j=i+1 ; j<num.length ;  j++) {
				System.out.print("(" + curr + "," + num[j] + ")");
				tp++;
			}
			System.out.println();
		}
		System.out.println("Total number of pairs: " + tp);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int array[] = {1,2,3,4,5,6};
		pairs(array);
	}

}
//for printing total number of pairs we will use variable tp
//Tp formula = n(n-1)/2