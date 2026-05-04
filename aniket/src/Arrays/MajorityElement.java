package Arrays;

/*
Given an array nums of size n, return the majority element.

The majority element is the element that appears more than ⌊n / 2⌋ times. You may assume that the majority element always exists in the array.
 */
class MajorityElement {
    public int majorityElement(int[] nums) {

        /*can use some extra space to store occurrence as key value pari
        or just by a majority of the array to occur in the middle, goes as a
         */
        Arrays.sort(nums);
        return nums[nums.length/2];

    }
}
