package Coefficient;
import java.util.*;
public class Palindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter number to check if its palindrome: ");
		int n = scan.nextInt();
		
		if(isPalindrome(n)) {
			System.out.println(n + " It is a palindrome");
		}
		else {
			System.out.println(n + " It is not a palindrome");

		}		
	}
	
	public static boolean isPalindrome(int num) {
		int pnum = num;
		int rev = 0;
		while(pnum > 0) {
			int remainder = pnum%10;
			rev = rev * 10 + remainder ;
			pnum = pnum / 10;
		}
		if(num == rev) {
			return true;
		}else {
			return false;
		}
		
	}
	
	

}
