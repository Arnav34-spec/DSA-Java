package Arrays;

import java.util.HashSet;

//     Longest Consecutive Sequence
public class Video13 {
    public int longestConsecutive(int[] nums){ // TC -> O(N), SC -> O(N)
        HashSet<Integer> set = new HashSet<>() ;
        for (int i = 0; i < nums.length; i++) {
            set.add(nums[i]) ;
        }
        int length = 0 ;
        int max = 0 ;
        for(int x : set){
            if (!set.contains(x-1)){
                length = 1 ;
                int element = x ;
                while (set.contains(element+1)){
                    element++ ;
                    length++ ;
                }
                max = Math.max(length, max) ;
            }
        }
        return max ;
    }
}
