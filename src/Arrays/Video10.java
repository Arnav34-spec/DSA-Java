package Arrays;
//    Best Time to Buy and Sell Stock
public class Video10 {
    public int maxProfit(int[] nums){ // TC -> O(N), SC -> O(1)
        int minimum = Integer.MAX_VALUE ;
        int profit = 0 ;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] < minimum){
                minimum = nums[i] ;
            }
            profit = Math.max(profit, nums[i] - minimum) ;
        }
        return profit ;
    }
}
