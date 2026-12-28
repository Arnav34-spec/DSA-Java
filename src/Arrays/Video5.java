package Arrays;

import java.util.Arrays;
import java.util.HashMap;

//      2 Sum
public class Video5 {
//    BRUTE
    public int[] twoSum(int[] nums, int target){ // TC -> O(N^2), SC -> O(1)
        for (int i = 0; i < nums.length; i++) {
            for (int j = i+1; j < nums.length ; j++) {
                if (nums[i] + nums[j] == target){
                    return new int[]{i, j} ;
                }
            }
        }
        return new int[]{-1,-1} ;
    }
//    OPTIMAL
    public int[] twoSum1(int[] nums, int target){ // TC -> O(N), SC -> O(N)
        HashMap<Integer, Integer> map = new HashMap<>() ;
        for (int i = 0; i < nums.length; i++) {
            if (map.containsKey(target-nums[i])){
                return new int[]{i, map.get(target-nums[i])} ;
            }
            else map.put(nums[i], i) ;
        }
        return new int[]{-1,-1} ;
    }
//    GREEDY APPROACH (Index Not Needed)
    public int[] twoSum2(int[] nums, int target){ // TC -> O(N*log(N)), SC -> O(1)
        Arrays.sort(nums);
        int i = 0 ;
        int j = nums.length-1 ;
        while (i < j){
            int sum = nums[i] + nums[j] ;
            if (sum < target){
                i++ ;
            } else if (sum > target) {
                j-- ;
            }
            else {
                return new int[]{nums[i], nums[j]} ;
            }
        }
        return new int[]{-1,-1} ;
    }
}
