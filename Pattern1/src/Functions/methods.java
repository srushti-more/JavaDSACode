package Functions;

public class methods {

	public static void main(String args[]) {
		
		//Product of a and b
//		int prod = multiply(8 , 56);
//		System.out.println("a * b = " + prod);
//		
//		prod = multiply(89 , 6);
//		System.out.println("a * b = " + prod);
		
		System.out.println(factorial(4));
		System.out.println(sumOfn(15));

	}
	
//	public static int multiply(int a, int b) {
//		
//		int product = a * b;
//		return product;
//	}
	
	
	public static int factorial(int n) {
		int f = 1;
		for( int i = 1 ; i <= n ; i++) {
			f = f * i;
		}
		return f;
		
	}

	public static int sumOfn(int num) { 
		int s = 0;
		for( int i = 1 ; i <= num ; i++) { 
			s = s + i;
		}
		return s;
	}
	
}
