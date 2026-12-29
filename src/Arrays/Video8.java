package Arrays;
//     Maximum Subarray Sum
public class Video8 {
//    BRUTE
    public int maxSubArray(int[] nums){ // TC -> O(N^2), SC -> O(1)
        int sum = 0 ;
        int max = Integer.MIN_VALUE ;
        for (int i = 0; i < nums.length; i++) {
            sum = 0 ;
            for (int j = i; j < nums.length; j++) {
                sum += nums[j] ;
                max = Math.max(max, sum) ;
            }
        }
        return max ;
    }
//    OPTIMAL (Kadane's Algorithm)
    public int maxSubArray1(int[] nums){ // TC -> O(N), SC -> O(1)
        int max = Integer.MIN_VALUE ;
        int sum = 0 ;
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i] ;
            if (sum > max){
                max = sum ;
            }
            if (sum < 0){
                sum = 0 ;
            }
        }
        return max ;
    }
}
