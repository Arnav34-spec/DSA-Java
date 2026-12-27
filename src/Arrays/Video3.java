package Arrays;

import java.util.HashMap;

public class Video3 {
//    Missing number
    public int missingNumber(int[] nums){ // TC -> O(N), SC -> O(1)
        int sum = nums.length*(nums.length+1)/2 ;
        int sum1 = 0 ;
        for (int i = 0; i < nums.length; i++) {
            sum1 += nums[i] ;
        }
        return sum - sum1 ;
    }
//    Maximum Consecutive 1s
    public int maximumOnes(int[] nums){ // TC -> O(N), SC -> O(1)
        int count = 0 ;
        int max = 0 ;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 1){
                count++ ;
            }
            else {
                count = 0 ;
            }
            max = Math.max(max, count) ;
        }
        return max ;
    }
//    Find a number that appears once and others twice

//    BRUTE
    public int appearsOnce(int[] nums){ // TC -> O(N), SC -> O(N)
        HashMap<Integer, Integer> map = new HashMap<>() ;
        for (int i = 0; i < nums.length; i++) {
            if (!map.containsKey(nums[i])){
                map.put(nums[i], 1) ;
            }
            else {
                map.put(nums[i], map.getOrDefault(nums[i], 0) + 1) ;
            }
        }
        for (int i = 0; i < nums.length; i++) {
            if (map.get(nums[i]) == 1){
                return nums[i] ;
            }
        }
        return -1 ;
    }
//    OPTIMAL
    public int appearsOnce1(int[] nums){ // TC -> O(N), SC -> O(1)
        int xor = 0 ;
        for (int i = 0; i < nums.length; i++) {
            xor ^= nums[i] ;
        }
        return xor ;
    }
}
