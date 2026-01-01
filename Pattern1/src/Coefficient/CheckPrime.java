package Coefficient;

public class CheckPrime {
//	public static boolean isPrime(int a) {
//		boolean isPrime = true;
//		for(int  i = 2 ; i <= a-1 ; i++) {
//			if(a % 2 == 0) {
//				isPrime = false;
//				break;
//			}
//		}
//		return isPrime;
//	}
	
	//Optimized code for checking prime
	public static boolean isPrime(int n) {
		if(n == 2) {
			return true;
		}
		
		for(int i = 2; i <= Math.sqrt(n); i++) {
			if(n % i == 0) {
				return false;
			}
		}
		return true;
	}
	
//Print all primes in range
	public static void PrimeinRange(int n) {
		for(int i = 2 ; i <= n ; i++) {
			if(isPrime(i)) {
				//true
				System.out.print(i + " ");
			}
		}
		System.out.println();
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		PrimeinRange(200);
	}
	

}
