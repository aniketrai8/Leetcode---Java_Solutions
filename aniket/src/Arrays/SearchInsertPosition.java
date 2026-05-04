package Arrays;

/*
Given a sorted array of distinct integers and a target value, return the index if the target is found. If not, return the index where it would be if it were inserted in order.

You must write an algorithm with O(log n) runtime complexity.
 */
class SearchInsertPosition {
    public int SearchInsert(int[] nums, int target) {

        /*comparing where the values of target to the current array values
         since it is to be achieved under O(logn) we can go with Binary Seach

         */

        int left=0;
        int right= nums.length-1;

        while(left<=right){
            int mid= left+(right-left)/2;

            if(nums[mid]==target){
                return mid;
            }
            else if(nums[mid]<target){
                left=mid+1;
            } else{
                right= mid-1;
            }
        }

        return left;

    }
}
