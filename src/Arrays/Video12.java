package Arrays;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

//    Leaders in an Array
public class Video12 {
    public ArrayList<Integer>  leaders(int[] nums){ // TC -> O(N), SC -> O(1)
        ArrayList<Integer> leader = new ArrayList<>() ;
        int maximumSeen = Integer.MIN_VALUE ;
        for (int i = nums.length-1; i >=0 ; i--) {
            if (nums[i] > maximumSeen){
                leader.add(nums[i]) ;
                maximumSeen = nums[i] ;
            }
        }
        Collections.reverse(leader);
        return leader ;
    }
}
