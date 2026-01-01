package Coefficient;

public class binaryToDec {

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
