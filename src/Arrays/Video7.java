package Arrays;

import java.util.HashMap;
//    MAJORITY ELEMENT
public class Video7 {
//    BRUTE
    public int majorityElement(int[] nums){ // TC -> O(N), SC -> O(N)
        HashMap<Integer, Integer> map = new HashMap<>() ;
        for (int i = 0; i < nums.length; i++) {
            if (!map.containsKey(nums[i])){
                map.put(nums[i], 1) ;
            }
            else {
                map.put(nums[i], map.getOrDefault(nums[i], 0) + 1) ;
            }
        }
        int max = 0 ;
        int element = 0 ;
        for (int i = 0; i < nums.length; i++) {
            if (map.get(nums[i]) > max){
                max = map.get(nums[i]) ;
                element = nums[i] ;
            }
        }
        if (max > nums.length/2) return element ;
        return -1 ;
    }
//    OPTIMAL (MOORE'S VOTING ALGORITHM)
    public int majorityElement1(int[] nums){ // TC -> O(N), SC -> O(1)
        int candidate = 0 ;
        int count = 0 ;
        for (int i = 0; i < nums.length; i++) {
            if (count == 0){
                candidate = nums[i] ;
            }
            if (nums[i] == candidate) count++ ;
            else count-- ;
        }
        count = 0 ;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == candidate) count++ ;
        }
        if (count > nums.length/2) return candidate ;
        return -1 ;
    }
}
