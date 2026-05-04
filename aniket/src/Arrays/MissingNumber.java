package Arrays;

/*
Given an array nums containing n distinct numbers in the range [0, n], return the only number in the range that is missing from the array.
 */
class MissingNumber {
    public int missingNumber(int[] nums) {
        /*
        Instead of using a Hashmap that would use an extra space, using an XOR approach is very ideal
         */
        int xor = nums.length;

        for (int i = 0; i < nums.length; i++) {

            xor ^= i ^ nums[i];
        }

        return xor;
    }
}



