package Functions;
import java.util.*;

public class EvenOdd {
	public static boolean isEven(int n) {
		if(n % 2 == 0) {
			return true;
		}
		return false;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter an integer : ");
//		int a = sc.nextInt();
		System.out.print(isEven(119));

	}
	

}
