package Arrays;

import java.util.HashMap;

public class Video4 {
//    Longest SubArray with given sum (Positives)

//    BRUTE
    public int subarray(int[] nums, int target){ // TC -> O(N^2), SC -> O(1)
        int sum = 0 ;
        int length = 0 ;
        int max = 0 ;
        for (int i = 0; i < nums.length; i++) {
            sum = 0 ;
            length = 0 ;
            for (int j = i; j < nums.length; j++) {
                sum += nums[j] ;
                length++ ;
                if (sum == target){
                    max = Math.max(length, max) ;
                }
            }
        }
        return max ;
    }
//    BETTER
    public int subarray1(int[] nums, int target){ // TC -> O(N), SC -> O(N)
        HashMap<Integer, Integer> map = new HashMap<>() ;
        int sum = 0 ;
        int max = 0 ;
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i] ;
            if (sum == target){
                max = Math.max(max, i + 1) ;
            }
            if (map.containsKey(sum - target)){
                max = Math.max(max, i - map.get(sum-target)) ;
            }
            if (!map.containsKey(sum)){ // only want the earliest one so that i get max len
                map.put(sum, i) ;
            }
        }
        return max ;
    }
//    OPTIMAL
    public int subarray2(int[] nums, int target){ // TC -> O(N), SC -> O(1)
        int sum = 0 ;
        int max = 0 ;
        int i = 0 ;
        int j = 0 ;
        while (j < nums.length){
            sum += nums[j] ;
            while (sum > target && i <= j) {
                sum -= nums[i];
                i++;
            }
            if (sum == target){
                max = Math.max(max, j-i+1) ;
            }
            j++ ;
        }
        return max ;
    }
    //    Longest SubArray with given sum (Negatives)
    public int subarray3(int[] nums, int target){ // TC -> O(N), SC -> O(N)
        HashMap<Integer, Integer> map = new HashMap<>() ;
        int sum = 0 ;
        int max = 0 ;
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i] ;
            if (sum == target){
                max = Math.max(max, i + 1) ;
            }
            if (map.containsKey(sum - target)){
                max = Math.max(max, i - map.get(sum-target)) ;
            }
            if (!map.containsKey(sum)){ // only want the earliest one so that i get max len
                map.put(sum, i) ;
            }
        }
        return max ;
    }
}
