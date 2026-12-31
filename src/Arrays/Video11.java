package Arrays;

import java.util.Arrays;

//    Next Permutation
public class Video11 {
    public void helper(int[] nums, int start, int end){
        while (start <= end){
            int temp = nums[start] ;
            nums[start] = nums[end] ;
            nums[end] = temp ;
            start++ ;
            end-- ;
        }
    }
    public void nextPermutation(int[] nums){ // TC -> O(N), SC -> O(1)
//        Find Break Point
        int pivot = -1 ;
        for (int i = nums.length-2; i >=0 ; i--) {
            if (nums[i] < nums[i+1]){
                pivot = i ;
                break;
            }
        }
        // 2. If no breakpoint exists, reverse the entire array
        if (pivot == -1) {
            helper(nums, 0, nums.length - 1);
            return;
        }
//        Find minimum on the right side of pivot so that you stay close
        for (int i = nums.length-1; i > pivot ; i--) {
            if (nums[i] > nums[pivot]){
                int temp = nums[i] ;
                nums[i] = nums[pivot] ;
                nums[pivot] = temp ;
                break;
            }
        }

//        reverse elements after pivot
        helper(nums, pivot+1, nums.length-1);
    }
}
