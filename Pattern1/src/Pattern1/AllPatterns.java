package Pattern1;
import java.util.*;


//Normal left hand Pattern = print first / then println nextline
//right hand pattern = space print() /  print("*") / then println nextline
//triangle pattern = space print() / print("* ") / then println for nextline
//Inverted pattern = in 2nd loop we will write j <= n - i + 1 or alternate simple method is that we  will assume i = 0 rather than i = 1 and in first
//for loop i will write for( int i = 0 ; i < n ; i++) that's it.
//Hollow Rectangle = 
public class AllPatterns {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter number to print pattern: ");
		Scanner scanner =  new Scanner(System.in);
//		int n = scanner.nextInt();
//Left hand pattern
//		for (int i=1 ; i<=n ; i++) {
//			for(int j=1 ; j<=i ; j++) {
//				System.out.print("* ");
//			}
//			System.out.println();
//		}
		
//Right hand pattern
//		for(int i = 1 ; i <= n ; i++) {
//			for(int j = 1 ; j<= n-i ; j++) {
//				System.out.print(" ");
//			}
//			for(int j = 1 ; j<=i ; j++) {
//				System.out.print("*");
//			}
//			System.out.println();
//		}
		
//Triangle Pattern
//		for(int i = 1 ;i <= n ; i++) {
//			for(int j = 1; j <= n-i ; j++) {
//				System.out.print(" ");
//			}
//			for(int j = 1 ; j <= i ; j++) {
//				System.out.print("* ");
//			}
//			System.out.println();
//		}
		
//Inverted pattern
//		for(int i = 1 ; i <= n; i++) {
//			for(int j = 1 ; j <= n - i + 1 ; j++) {
//				System.out.print("* ");
//			}
//			System.out.println();
//		}
		
//Filled Rectangle
//		System.out.println("Enter rows : ");
//		int row = scanner.nextInt();
//
//		System.out.println("Enter column : ");
//		int column = scanner.nextInt();
		
//		for(int i = 1 ; i <= row ; i++) {
//			for (int j = 1 ; j <= column ; j++) {
//				System.out.print("* ");
//			}
//			System.out.println();
//		}
		
//Hollow Rectangle 
//		for(int i = 1 ; i <= row ; i++) {
//			for(int j = 1 ; j <= column ; j++) {
//				if(i==1 || i==row || j==1 || j==column) {
//					System.out.print("* ");
//				}else {
//					System.out.print(" ");
//				}
//			}
//			System.out.println();
//
//		}
		
//Filled Rhombus
//		for(int i=1 ; i<=row ; i++) {
//			for(int k = 1 ; k <=row-i ; k++) {
//				System.out.print(" ");
//			}
//			for(int j=1 ; j<=column ; j++) {
//				System.out.print("*");
//			}
//			System.out.println();
//		}

//Hollow Rhombus
//		for(int i = 1 ; i<=row ; i++) {
//			for(int j = 1 ; j<=row-i ; j++) {
//				System.out.print(" ");
//			}
//			for(int k=1 ; k<=column ; k++) {
//				if(i==1 || i==row || k==1 || k==column) {
//					System.out.print("*");
//				}else {
//					System.out.print(" ");
//				}
//			}
//			System.out.println();
//		}
		
//Inverted half pyramid with numbers		
		int n = scanner.nextInt();
		
//		for(int i =1 ; i<=n ; i++) {
//			for(int j=1 ; j<=i ; j++) {
//				System.out.print(j + " ");
//			}
//			System.out.println();
//		}
		
//Floyds Triangle pattern
//		int counter = 1;
//		for(int i=1 ; i<=n ; i++) {
//			for(int j=1 ; j<=i ; j++) {
//				System.out.print(counter + " ");
//				counter++;
//			}
//			System.out.println();
//		}
		
// 0-1 triangle pattern
//		for(int i=1 ; i<= n ;i++) {
//			for(int j =1 ; j<=i ; j++) {
//				if((i+j) % 2 == 0) {
//					System.out.print("1" + " ");
//				}else {
//					System.out.print("0" + " ");
//				}
//			}
//			System.out.println();
//		}
//Butterfly pattern	
		//1st half
//		for(int i=1 ; i<=n ; i++) {
//			//star
//			for(int j=1 ; j<= i ; j++) {
//				System.out.print("*");
//			}
//			//space
//			for(int j=1 ; j<=2*(n-i) ; j++) {
//				System.out.print(" ");
//			}
//			//star
//			for(int j=1 ; j<=i ; j++) {
//				System.out.print("*");
//			}
//			System.out.println();
//		}
//		//2nd half
//		for(int i=n ; i>=1 ; i--) {
//			//star
//			for(int j=1 ; j<= i ; j++) {
//				System.out.print("*");
//			}
//			//space
//			for(int j=1 ; j<=2*(n-i) ; j++) {
//				System.out.print(" ");
//			}
//			//star
//			for(int j=1 ; j<=i ; j++) {
//				System.out.print("*");
//			}
//			System.out.println();
//		}
		
//Diamond Pattern	
//		1st half
		for(int i=1 ; i<=n ; i++) {
			for(int j=1 ; j<=n-i ; j++) {
				System.out.print(" ");
			}
			for(int j=1 ; j<=i ; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
		//2nd half
		for(int i = n ; i>= 1 ; i--) {
			for(int j=1 ; j<=n-i ; j++) {
				System.out.print(" ");
			}
			for(int j=1 ; j<=i ; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
	}
}
