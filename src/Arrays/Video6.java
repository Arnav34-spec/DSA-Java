package Arrays;
//     Sort an Array of 0, 1 and 2
public class Video6 {
    public void sortColors(int[] nums){ // TC -> O(N^2), SC -> O(1)
        for (int i = 0; i < nums.length; i++) {
            boolean swapped = false ;
            for (int j = 0; j < nums.length-i-1; j++) {
                if (nums[j] > nums[j+1]){
                    int temp = nums[j] ;
                    nums[j] = nums[j+1] ;
                    nums[j+1] = temp ;
                    swapped = true ;
                }
            }
            if (!swapped){
                break;
            }
        }
    }
//    OPTIMAL  (Dutch National Flag Algorithm)
    public void helper(int[] nums, int start, int end){
        int temp = nums[start] ;
        nums[start] = nums[end] ;
        nums[end] = temp ;
    }
    public void sortColors1(int[] nums){ // TC -> O(N), SC -> O(1)
        int left = 0 ;
        int right = nums.length-1 ;
        int mid = 0 ;
        while (mid <= right){
            if (nums[mid] == 2){
                helper(nums, mid, right);
                right-- ;
            } else if (nums[mid] == 0) {
                helper(nums, mid, left);
                left++ ;
                mid++ ;
            }
            else mid++ ;
        }
    }
}
