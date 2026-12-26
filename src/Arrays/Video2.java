package Arrays;

import java.util.Arrays;
import java.util.HashSet;

public class Video2 {
//  Left rotate by 1 place
    public void leftRotate(int[] nums){ // TC -> O(N), SC -> O(1)
        int temp = nums[0] ;
        for (int i = 0; i < nums.length-1; i++) {
            nums[i] = nums[i+1] ;
        }
        nums[nums.length-1] = temp ;
    }
//    Left rotate by k places

//    BRUTE FORCE
    public void leftRotate1(int[] nums, int k){ // TC -> O(N), SC -> O(N)
        k = k % nums.length ;
        if (k == 0) return;
        int[] temp = new int[k] ;
        for (int i = 0; i < k; i++) {
            temp[i] = nums[i] ;
        }
        int j = 0 ;
        for (int i = k; i < nums.length ; i++) {
            nums[j] = nums[i] ;
            j++ ;
        }
        j = temp.length - 1;
        for (int i = nums.length-1; i >=k ; i--) {
            nums[i] = temp[j] ;
            j-- ;
        }
    }
//    OPTIMAL
    public void helper(int[] nums, int start, int end){
        while (start <= end){
            int temp = nums[start] ;
            nums[start] = nums[end] ;
            nums[end] = temp ;
            start++ ;
            end-- ;
        }
    }
    public void leftRotate2(int[] nums, int k){ // TC -> O(N), SC -> O(1)
        k = k % nums.length ;
        if (k == 0) return;
        helper(nums, 0, k-1);
        helper(nums, k, nums.length-1);
        helper(nums, 0, nums.length-1);
    }
//    Move All zeroes to the end
    public void moveZeroes(int[] nums){ // TC -> O(N), SC -> O(1)
        int i = 0 ;
        int j = 0 ;
        while(j < nums.length){
            if(nums[j] != 0){
                int temp = nums[i] ;
                nums[i] = nums[j] ;
                nums[j] = temp ;
                j++ ;
                i++ ;
            }
            else {
                j++ ;
            }
        }
    }
//    Linear Search
    public int linearSearch(int[] nums, int target){// TC -> O(N), SC -> O(1)
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == target){
                return i ;
            }
        }
        return -1 ;
    }
//    Union of Two Sorted Arrays
public int[] union(int[] arr1, int[] arr2) { // TC -> O(N+M), SC -> O(1)
    int i = 0;
    int j = 0;
    int k = 0;

    int[] answer = new int[arr1.length + arr2.length];

    while (i < arr1.length && j < arr2.length) {
        int value;

        if (arr1[i] < arr2[j]) {
            value = arr1[i];
            i++;
        } else if (arr1[i] > arr2[j]) {
            value = arr2[j];
            j++;
        } else {
            value = arr1[i];
            i++;
            j++;
        }

        // Add only if it is not already in the result
        if (k == 0 || answer[k - 1] != value) {
            answer[k] = value;
            k++;
        }
    }

    // Process remaining elements of arr1
    while (i < arr1.length) {
        if (k == 0 || answer[k - 1] != arr1[i]) {
            answer[k] = arr1[i];
            k++;
        }
        i++;
    }

    // Process remaining elements of arr2
    while (j < arr2.length) {
        if (k == 0 || answer[k - 1] != arr2[j]) {
            answer[k] = arr2[j];
            k++;
        }
        j++;
    }

    return Arrays.copyOf(answer, k);
}
//    Intersection of Two Arrays
    public int[] intersection(int[] arr1, int[] arr2){ // TC -> O(N+M), SC -> O(1)
        int[] answer = new int[arr1.length + arr2.length] ;
        int i = 0 ;
        int j = 0 ;
        int k = 0 ;
        while (i < arr1.length && j < arr2.length){
            if (arr1[i] < arr2[j]){
                i++ ;
            } else if (arr1[i] > arr2[j]) {
                j++ ;
            }
            else {
                answer[k] = arr1[i] ;
                i++ ;
                j++ ;
                k++ ;
            }
        }
        return Arrays.copyOf(answer, k) ;
    }
//    Intersection of Two unsorted Arrays
public int[] intersection1(int[] nums1, int[] nums2) {
    HashSet<Integer> set1 = new HashSet<>() ;
    HashSet<Integer> set2 = new HashSet<>() ;
    for(int x : nums1){
        set1.add(x) ;
    }
    for(int x : nums2){
        set2.add(x) ;
    }
    int[] answer = new int[set1.size() + set2.size()] ;
    int i = 0 ;
    for(int x : set1){
        if(set2.contains(x)){
            answer[i] = x ;
            i++ ;
        }
    }
    return Arrays.copyOf(answer, i) ;
}
}
