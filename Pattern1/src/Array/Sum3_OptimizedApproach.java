package Array;
import java.util.*;

public class Sum3_OptimizedApproach {
	
	//Time complexity = O (N^2)
		public List<List<Integer>> threeSum(int[] num) {
		    int n = num.length;
		    Arrays.sort(num); // Sorting helps the Set identify duplicates correctly
		    Set<List<Integer>> s = new HashSet<>();
		    
		    // i goes to n-3
		    for (int i = 0; i < n - 2; i++) {
		        int low = i + 1;
		        int high = n - 1;
		        
		        while(low < high) {
		        	int sum = num[i] + num[low] + num[high];
		        	
		        	if(sum==0) {
		        		s.add(Arrays.asList(num[i] + num[low] + num[high]));
		        		low++;
		        		high--;
		        	} else if(sum<0) {
		        		low++;
		        	} else {
		        		high--;
		        	}
		        }
		        
		    }
		    return new ArrayList<>(s);
		}
		
		public static void main(String[] args) {
	        // 1. Create an instance of the class
	        Sum3 obj = new Sum3();
	        
	        // 2. Define a test case
	        int[] input = {-1, 0, 1, 2, -1, -4};
	        
	        // 3. Call the method and store the result
	        List<List<Integer>> result = obj.threeSum(input);
	        
	        // 4. Print the output
	        System.out.println("The unique triplets that sum to zero are:(Optimzed Approach)");
	        System.out.println(result);
	    }
}
