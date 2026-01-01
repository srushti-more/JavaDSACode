package Array;
import java.util.*;

//Time complexity of this program is O(n)

public class buyAndsellStocks {

	public static int buysellStocks(int prices[]) {
		int buyprice = Integer.MAX_VALUE;
		int maxprofit = 0;
		for(int i=0 ; i<prices.length ; i++) {
			if(buyprice < prices[i]) {
				int profit = prices[i] - buyprice; //todays profit
				
				maxprofit = Math.max(maxprofit, profit);
			}else {
				buyprice = prices[i];
			}
		}
		
		return maxprofit;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int prices[] = {7,1,5,3,6,4};
		System.out.println(buysellStocks(prices));
	}

}
//so here in this program when the price of stock is 1 we will purchase the stock and when  the price of stock is 6 which
//is high price we will sell the stocks on that price of 6 . here the difference of buying price and selling the stock 
//is considered as our maximum profit.
