package Functions;
import java.util.*;

public class AverageThreeNum {
	public static int Average() {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter 1st number : ");
		int x = scan.nextInt() ;
		System.out.println("Enter 2nd number : ");
		int y = scan.nextInt() ;
		System.out.println("Enter 3rd number : ");
		int z = scan.nextInt() ;
		
		int Avg = x+y+z/3;
		return Avg;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(	"Average of 3 numbers is : " + Average());
	}

}
