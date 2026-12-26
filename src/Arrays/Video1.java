package Arrays;

import java.util.HashSet;

public class Video1 {
//    Largest element in an array
    public int largest(int[] array){ // TC -> O(N), SC -> O(1)
        int largest = array[0] ;
        for (int i = 1; i < array.length; i++) {
            if (array[i] > largest){
                largest = array[i] ;
            }
        }
        return largest;
    }
//    Largest element in an array
    public int slargest(int[] array){ // TC -> O(N), SC -> O(1)
        int largest = array[0] ;
        int slargest = -1 ;
        for (int i = 1; i < array.length; i++) {
            if (array[i] > largest){
                slargest = largest ;
                largest = array[i] ;
            }
            else if (array[i] < largest && array[i] > slargest){
                slargest = array[i] ;
            }
        }
        return slargest ;
    }
//    Check if array is sorted
    public boolean isSorted(int[] array){ // TC -> O(N), SC -> O(1)
        for (int i = 0; i < array.length-1; i++) {
            if (array[i] > array[i+1]){
                return false ;
            }
        }
        return true ;
    }
//    Remove duplicates from unsorted array
    public int[] removeDuplicates(int[] array){ // TC -> O(N), SC -> O(N)
        HashSet<Integer> set = new HashSet<>() ;
        for(int x : array){
            set.add(x) ;
        }
        int[] answer = new int[set.size()] ;
        int i = 0 ;
        for(int x : set){
            answer[i] = x ;
            i++ ;
        }
        return answer ;
    }
//    Remove duplicates from sorted array
    public int removeDuplicates1(int[] nums){ // TC -> O(N), SC -> O(1)
        int i = 0 ;
        int j = 1 ;
        while(j < nums.length){
            if(nums[i] == nums[j]){
                while( j < nums.length && nums[i] == nums[j]){
                    j++ ;
                }
            }
            else {
                nums[i + 1] = nums[j];
                i++;
                j++ ;
            }
        }
        return i+1 ;
    }
}
