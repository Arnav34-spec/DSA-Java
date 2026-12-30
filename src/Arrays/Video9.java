package Arrays;
//     Rearranging array elements by size
public class Video9 {
//    BRUTE
    public int[] rearrangeArray(int[] nums){ // TC -> O(N), SC -> O(N)
        int[] pos = new int[nums.length/2];
        int[] neg = new int[nums.length/2] ;
        int positive = 0 ;
        int negative = 0 ;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > 0){
                pos[positive] = nums[i] ;
                positive++ ;
            }
            else {
                neg[negative] = nums[i] ;
                negative++ ;
            }
        }
        int i = 0 ;
        int j = 0 ;
        int k = 0 ;
        while (j < neg.length){
            nums[k] = pos[i] ;
            i++ ;
            k++ ;
            nums[k] = neg[j] ;
            j++ ;
            k++ ;
        }
        return nums ;
    }
//    OPTIMAL
    public int[] rearrangeArray1(int[] nums){ // TC -> O(N), SC -> O(N)
        int[] answer = new int[nums.length] ;
        int pos = 0 ;
        int neg = 1 ;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > 0){
                answer[pos] = nums[i] ;
                pos += 2 ;
            }
            else {
                answer[neg] = nums[i] ;
                neg += 2 ;
            }
        }
        return answer ;
    }
}
