package Functions;
import java.util.*;

public class SumOfNumbers {

	public static int sumDigit(int n) {
		int sum = 0;
		while(n > 0) {
			int lastDigit = n%10;
			sum = sum + lastDigit;
			n /= 10;
		}
		return sum;
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter an integer:");
		int digit = scan.nextInt();
		System.out.println("The sum of digit is : " + sumDigit(digit));
	}

}
