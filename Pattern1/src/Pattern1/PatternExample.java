package Pattern1;
import java.util.*;

//Three steps to print a pattern
// 1. Outer loop 
// 2. Inner loop
// 3. What to print

public class PatternExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Half Pyramid
//		int n = 4;
//		for(int i = 1 ; i <= n ; i++) {
//			for(int j = 1 ; j <= i ; j++) {
//				System.out.print("*");
//			}
//			System.out.println(" ");
//		}
		
		//Number Pyramid
		
//		int n = 4;
//		for(int i = 1 ; i <= n ; i++) {
//			for(int num = 1 ; num <= i ; num++) {
//				System.out.print(num);
//			}
//			System.out.println();
//		}
		
		//Character Pattern
//		Scanner sb = new Scanner(System.in);
//		System.out.println("Enter a number: ");
//		int n = sb.nextInt();		
//		char ch = 'A';
//
//		for(int i = 1 ; i <= n ; i++) {
//			for(int j = 1 ; j <= i ; j++) {
//				System.out.print(ch);
//				ch++;
//			}
//			System.out.println(" ");
//		}
		
		//Inverted star pattern
		
//		int n = 4;
//		for(int i = 1 ; i <= n ; i++) {
//			for(int j = 1 ; j <= n - i + 1 ; j ++) {
//				System.out.print("*");
//			}
//			System.out.println(" ");
//			
//		}
		
		
		//Advanced Patterns
		
		//Hollow Rectangle
		
		
		int prod = multiply(8 , 56);
		System.out.println("a * b = " + prod);
		
		prod = multiply(89 , 6);
		System.out.println("a * b = " + prod);

	}
	
	public static int multiply(int a, int b) {
		
		int product = a * b;
		return product;
	}

}
