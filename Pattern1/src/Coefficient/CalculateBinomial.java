package Coefficient;

public class CalculateBinomial {

	public static int factorial(int n){
		int f = 1;
		
		 for(int i = 1 ; i <= n ; i++) {
			  f = f * i ;
		 }
		 return f;
	}
	
	
	public static int CalculateBinomial(int n , int r) {
		int factn = factorial(n);
		int factr = factorial(r);
		int factd = factorial(n-r);
		
		int BCoefficient = factn / (factr * factd);
		return BCoefficient;
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(CalculateBinomial(5 ,2 ));
		
	}

}
