class Solution {
    public int findMin(int[] nums) {
     // we know what kind of array it is 
     // we know it's been rotated when there is a smaller value on the right  

     int l = 0, r = nums.length - 1;
     int ret = nums[0];
     while(l <= r) {
        if (nums[l] < nums[r]) {
            ret = Math.min(ret, nums[l]);
            break;
        }

        int mid = l + (r - l) / 2;
        ret = Math.min(ret, nums[mid]);

        // so it seems like on of the 3 should the minimum, move search window to wherever that search window IntStream
        if (nums[mid] >= nums[l]){
            // l to mid is sorted, lowest val must be to the right
            l = mid + 1;
        } else {
            // mid to r is sorted, lowest val must be to the left 
            r = mid - 1;
        }
     }
     return ret;
    }
}
