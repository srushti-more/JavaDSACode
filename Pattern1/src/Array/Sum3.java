package Array;
import java.util.*;


//we will use HashSet because it doesn't store duplicate values.
//Set only stores unique elements. Hence no duplicate values.

//There are two ways to do this code . one is where Time complexity is O(N^3)  where we use 3 for loops to iterate and HashSet.
//Second one is Optimized solution where we use only 2 loops one for iterating values and 3 fixed pointers name ... i , low and high.
//and using low++ and high -- and also use set to store list . So here time complexity is O(N^2 log(N))
//logn is for set because it takes time to store values.
public class Sum3 {
//	Solution 1
	//Time complexity = O (N^3)
	public List<List<Integer>> threeSum(int[] num) {
	    int n = num.length;
	    Arrays.sort(num); // Sorting helps the Set identify duplicates correctly
//	    List<List<Integer>> ans = new ArrayList<>();
	    Set<List<Integer>> s = new HashSet<>();
	    
	    // i goes to n-3
	    for (int i = 0; i < n - 2; i++) {
	        // j starts after i and goes to n-2
	        for (int j = i + 1; j < n - 1; j++) {
	            // k starts after j and goes to n-1
	            for (int k = j + 1; k < n; k++) {
	                if (num[i] + num[j] + num[k] == 0) {
	                    s.add(Arrays.asList(num[i], num[j], num[k]));
	                }
	            }
	        }
	    }
//	    ans.addAll(s);
//	    return ans;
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
        System.out.println("The unique triplets that sum to zero are:");
        System.out.println(result);
    }
	
}
