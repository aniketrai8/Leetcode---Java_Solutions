package Arrays;

/*
PS -
Given an integer array nums sorted in non-decreasing order, remove the duplicates in-place such that each unique element appears only once. The relative order of the elements should be kept the same.

Consider the number of unique elements in nums to be k. After removing duplicates, return the number of unique elements k.

The first k elements of nums should contain the unique numbers in sorted order. The remaining elements beyond index k - 1 can be ignored.
 */

class RemoveDuplicatesFromSortedArray {
    public int RemoveDuplicateFromSortedArray(int[] nums) {
        /*using a map to store causes extra space we can just utilize that it is a sorted array
        two pointer approach
        first element is meant to be unique, it moves forward and checks with the last crosses element
         */

        if(nums.length==0) return 0;
        int k=1;

        for(int i=1;i<nums.length;i++){
            if(nums[i]!=nums[k-1]){
                nums[k]=nums[i];
                k++;
            }
        }

        return k;
    }
}
