package Coefficient;

public class BinaryToDecimal {
	//Decimal to Binary
	//(0) = (0)
	//(1) = (01)
	//(2) = (10)
	//(3) = (11)
	//(4) = (100)
	//(5) = (101)
	//(6) = (110)
	//(7) = (111)
	//(8) = (1000)
	//(9) = (1001)
	
	public static void binTodec(int binNum) {
		int myNum = binNum;
		int pow = 0;
		int decNum = 0;
		
		while(binNum > 0){
			int lastDigit = binNum % 10;
			decNum = decNum + (lastDigit * (int)Math.pow(2, pow));
			pow++;
			
			binNum = binNum/10;
		}
		System.out.print("Decimal of " + myNum + " = " + decNum);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		binTodec(111);
	}

}
